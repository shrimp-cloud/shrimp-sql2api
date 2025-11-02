package com.wkclz.sql2api.starter.schedule;

import com.alibaba.fastjson2.JSON;
import com.wkclz.auth.common.entity.AuthUserAuth;
import com.wkclz.auth.common.helper.PasswordHelper;
import com.wkclz.common.utils.SecretUtil;
import com.wkclz.redis.helper.RedisLockHelper;
import com.wkclz.sql2api.starter.config.Sql2ApiConfig;
import com.wkclz.sql2api.starter.dao.CasAuthMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author shrimp
 */
@Slf4j
@Component
public class AutoResetPwdSchedule {

    @Resource
    private CasAuthMapper casAuthMapper;
    @Resource
    private Sql2ApiConfig sql2ApiConfig;
    @Resource
    private RedisLockHelper redisLockHelper;
    @Resource
    private PasswordHelper passwordHelper;

    @Scheduled(cron = "12 * * * * *")
    public void execute() {

        String profilesActive = sql2ApiConfig.getProfilesActive();
        if (!"demo".equals(profilesActive)) {
            return;
        }

        String autoResetPwd = sql2ApiConfig.getAutoResetPwd();
        if (StringUtils.isBlank(autoResetPwd)) {
            return;
        }

        boolean lock = redisLockHelper.lock(this.getClass().getName());
        if (!lock) {
            log.info("密码重置 -> 锁竞争失败, 不执行 {}", this.getClass());
            return;
        }

        try {
            List<Map> maps = JSON.parseArray(autoResetPwd, Map.class);
            maps = maps.stream().filter(t -> t.get("userCode") != null && t.get("password") != null).toList();
            if (CollectionUtils.isEmpty(maps)) {
                return;
            }

            List<String> userCodes = maps.stream().map(t -> t.get("userCode").toString()).toList();
            List<AuthUserAuth> updatedUsers = casAuthMapper.getUpdatedUser(userCodes);
            if (CollectionUtils.isEmpty(updatedUsers)) {
                return;
            }

            Map<String, String> up = maps.stream().collect(Collectors.toMap(t -> t.get("userCode").toString(), t -> t.get("password").toString()));

            for (AuthUserAuth u : updatedUsers) {
                String oldPasswordEncrypt = u.getPassword();
                String newPassword = up.get(u.getUserCode());
                String newPasswordEncrypt = passwordHelper.getEncryptPassword(newPassword, u.getSalt());
                if (newPasswordEncrypt.equals(oldPasswordEncrypt)) {
                    continue;
                }

                u.setSalt(SecretUtil.getKey());
                newPasswordEncrypt = passwordHelper.getEncryptPassword(newPassword, u.getSalt());
                u.setPassword(newPasswordEncrypt);
                casAuthMapper.updateUserPassword(u);
            }

        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

    }

}
