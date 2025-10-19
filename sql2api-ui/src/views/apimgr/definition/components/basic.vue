<template>

  <el-row :gutter="20">
    <el-col :span="12">
      <el-form-item label="API 分组" prop="groupCode">
        <el-select v-model="form.groupCode" placeholder="API分组" filterable style="width: 666px">
          <el-option v-for="item in groupOptions" :key="item.groupCode" :label="item.groupName" :value="item.groupCode" />
        </el-select>
      </el-form-item>
      <el-form-item label="API 编码" prop="apiCode">
        <el-input v-model="form.apiCode" disabled placeholder="将自动生成!" />
      </el-form-item>
      <el-form-item label="API 名称" prop="apiName">
        <el-input v-model="form.apiName" placeholder="请输入API 名称" />
      </el-form-item>
      <el-form-item label="排序" prop="sort">
        <el-input v-model="form.sort" type="number" placeholder="请输入排序" />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" placeholder="请输入备注" />
      </el-form-item>
    </el-col>
    <el-col :span="12">
      <el-form-item label="API 方法" prop="apiMethod">
        <el-radio-group v-model="form.apiMethod">
          <el-radio-button v-for="item in Method" :key="item.key" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
      <el-form-item label="API 路径" prop="apiUri">
        <el-input v-model="form.apiUri" placeholder="请输入API 路径" />
      </el-form-item>
      <el-form-item label="返回值类型" prop="resultType">
        <el-radio-group v-model="form.resultType">
          <el-radio-button v-for="item in ReturnType" :key="item.key" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
      <el-form-item label="返回驼峰" prop="humpConversionSwitch">
        <el-radio-group v-model="form.humpConversionSwitch">
          <el-radio-button v-for="item in Boolean" :key="item.key" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
      <el-form-item label="启用" prop="enableFlag">
        <el-radio-group v-model="form.enableFlag">
          <el-radio-button v-for="item in Boolean" :key="item.key" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { sql2apiGroupOptions} from "@/api/apiGroup";
import Boolean from "@/entity/enums/Boolean.json"
import Method from "@/entity/enums/Method.json"
import ReturnType from "@/entity/enums/ReturnType.json"

const props = defineProps({
  form: {
    type: Object,
  },
})

defineExpose({init});
const groupOptions = ref([]);

function init() {
  getApiGroupOptions();
}

function getApiGroupOptions() {
  sql2apiGroupOptions().then(res => {
    groupOptions.value = res.data;
  });
}


</script>
