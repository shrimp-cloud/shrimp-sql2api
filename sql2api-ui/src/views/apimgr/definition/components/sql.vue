<template>
  <div>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-form-item label="返回值类型" prop="resultType">
          <el-radio-group v-model="form.resultType">
            <el-radio-button v-for="item in ReturnType" :key="item.key" :label="item.label" :value="item.value" />
          </el-radio-group>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="自动驼峰" prop="apiScriptAutocamel">
          <el-radio-group v-model="form.apiScriptAutocamel">
            <el-radio-button v-for="item in Boolean" :key="item.key" :label="item.label" :value="item.value" />
          </el-radio-group>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="独立Count" prop="apiScriptCountSwitch" v-if="form.resultType === 'PAGE'">
          <el-radio-group v-model="form.apiScriptCountSwitch">
            <el-radio-button v-for="item in Boolean" :key="item.key" :label="item.label" :value="item.value" />
          </el-radio-group>
        </el-form-item>
      </el-col>
    </el-row>


    <el-row :gutter="20">
      <el-col :span="form.apiScriptCountSwitch == 1 ? 12 : 24">
        <el-form-item label="数据脚本" prop="apiScript">
          <monaco-editor v-model="form.apiScript" language="sql" placeholder="请输入 数据脚本" height="240px"/>
        </el-form-item>
      </el-col>
      <el-col :span="12" v-if="form.apiScriptCountSwitch === 1">
        <el-form-item label="数据Count脚本" prop="apiScriptCount" label-width="110">
          <monaco-editor v-model="form.apiScriptCount" language="sql" placeholder="请输入 数据Count脚本" height="240px"/>
        </el-form-item>
      </el-col>
    </el-row>

    <el-divider content-position="right">
      <el-button link type="primary" icon="VideoPlay" @click="testScript" size="small" plain>
        脚本测试
      </el-button>
    </el-divider>
    <div style="width: 100%; position: sticky;">
      <el-table v-loading="loading" :data="dataList" size="small">
        <el-table-column
          v-for="item in headerList"
          :label="item"
          :prop="item"
          min-width="120">
          <template #default="{row}">
            <span>{{ row[item] }}</span>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total > 0"
        :total="total"
        :pageSizes="[10,20,30,50,100]"
        v-model:page="queryParams.current"
        v-model:limit="queryParams.size"
        @pagination="testScript"/>
    </div>
  </div>
</template>

<script setup lang="ts">
import MonacoEditor from '@/components/MonacoEditor'
import {sql2apiDefinitionTest} from "@/api/apiDefinition";
import ReturnType from "@/entity/enums/ReturnType.json"
import Boolean from "@/entity/enums/Boolean.json"

defineExpose({init});
const props = defineProps({
  form: {
    type: Object,
  },
})

const headerList = ref([]);
const dataList = ref([]);
const total = ref(0);
const loading = ref(false);
const queryParams = ref({
  current: 1,
  size: 10,
});

function init() {
  dataList.value = [];
}

function testScript() {
  loading.value = true;
  headerList.value = [];
  dataList.value = [];
  total.value = 0;
  sql2apiDefinitionTest({
    apiCode: props.form.apiCode,
    resultType: props.form.resultType,
    apiScript: props.form.apiScript,
    apiScriptCount: props.form.apiScriptCount,
    apiScriptAutocamel: props.form.apiScriptAutocamel,
    apiScriptCountSwitch: props.form.apiScriptCountSwitch,
    current: queryParams.value.current,
    size: queryParams.value.size,
  }).then(res => {
    if ('PAGE' === props.form.resultType) {
      const data = res.data;
      dataList.value = data.rows;
      total.value = data.total;
    } else {
      dataList.value = res.data;
    }

    if (dataList.value && dataList.value.length > 0) {
      const obj = dataList.value[0];
      headerList.value = Object.keys(obj);
    }

  }).finally(() => {
    loading.value = false;
  });
}

</script>

<style lang="scss" scoped>
.el-table {
  height: 320px;
}
</style>
