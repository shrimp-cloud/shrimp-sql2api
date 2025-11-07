package com.wkclz.sql2api.starter.schedule;

import com.wkclz.mybatis.bean.SqlScriptInfo;
import com.wkclz.mybatis.plugins.dbinit.DatabaseUpdateHelper;
import com.wkclz.redis.helper.RedisLockHelper;
import com.wkclz.sql2api.starter.config.Sql2ApiConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.session.SqlSession;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author shrimp
 */
@Slf4j
@Component
public class AutoResetDbSchedule {

    @Resource
    private SqlSession sqlSession;
    @Resource
    private Sql2ApiConfig sql2ApiConfig;
    @Resource
    private RedisLockHelper redisLockHelper;

    @Scheduled(cron = "24 48 05 * * *")
    public void execute() {
        String profilesActive = sql2ApiConfig.getProfilesActive();
        if (!"demo".equals(profilesActive)) {
            return;
        }

        Integer autoResetDb = sql2ApiConfig.getAutoResetDb();
        if (autoResetDb == null || autoResetDb != 1) {
            return;
        }

        boolean lock = redisLockHelper.lock(this.getClass().getName());
        if (!lock) {
            log.info("数据库重置 -> 锁竞争失败, 不执行 {}", this.getClass());
            return;
        }

        List<SqlScriptInfo> scripts = DatabaseUpdateHelper.scanSqlScripts();
        scripts = scripts.stream().filter(t -> "dml".equals(t.getType())).toList();

        // 需要清空的表
        List<String> tablenames = scripts.stream().map(SqlScriptInfo::getTableName).distinct().toList();

        // 根据上面的表名，完成数据清空，和重置 id 序号
        for (String tablename : tablenames) {
            // 清空表数据
            try {
                DatabaseUpdateHelper.executeStatement(sqlSession, "TRUNCATE TABLE " + tablename);
            } catch (Exception e) {
                log.warn("清空表 {} 失败: {}", tablename, e.getMessage());
            }
            
            // 重置自增ID（MySQL语法）
            try {
                DatabaseUpdateHelper.executeStatement(sqlSession, "ALTER TABLE " + tablename + " AUTO_INCREMENT = 1");
            } catch (Exception e) {
                log.warn("重置表 {} 自增ID失败: {}", tablename, e.getMessage());
            }
        }
        log.info("数据库重置完成，共处理 {} 张表", tablenames.size());

        // 重新入库
        List<String> sqls = scripts.stream().map(SqlScriptInfo::getScript).toList();
        DatabaseUpdateHelper.executeStatement(sqlSession, sqls);
        log.info("数据库入库完成，共处理 {} 条数据", sqls.size());
    }

}
