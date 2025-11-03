<template>
  <el-form :model="queryParams" ref="queryRef" :inline="true">
    <el-form-item prop="apiCode">
      <el-input v-model="queryParams.apiCode" placeholder="接口编码" disabled style="width: 160px" />
    </el-form-item>
    <el-form-item prop="fieldCode">
      <el-input v-model="queryParams.fieldCode" placeholder="字段编码, 模糊搜索" clearable style="width: 160px" @keyup.enter.native="handleQuery" />
    </el-form-item>
    <el-form-item prop="fieldName">
      <el-input v-model="queryParams.fieldName" placeholder="字段名称, 模糊搜索" clearable style="width: 160px" @keyup.enter.native="handleQuery" />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
    </el-form-item>
    <el-form-item style="float: right;">
      <el-button type="primary" plain icon="Plus" @click="handleExtract">从脚本提取</el-button>
      <el-button type="primary" plain icon="Plus" @click="handleAdd"/>
    </el-form-item>
  </el-form>
  <el-empty  v-if="!props.form.id" description="请将【基础信息】和【SQL脚本】进行一次保存后，再维护参数列表！" />
  <el-table v-loading="loading" :data="dataList" v-if="props.form.id">
    <el-table-column label="字段编码" prop="fieldCode" min-width="120"/>
    <el-table-column label="字段名称" prop="fieldName" min-width="120"/>
    <el-table-column label="参数类型" prop="fieldType" width="80">
      <template #default="{row}"><dict-tag :options="FieldType" :value="row.fieldType"/></template>
    </el-table-column>
    <el-table-column label="表单类型" prop="fieldFormType" width="80">
      <template #default="{row}"><dict-tag :options="FormType" :value="row.fieldFormType"/></template>
    </el-table-column>
    <el-table-column label="宽度" prop="width" width="80"/>
    <el-table-column label="排序" prop="sort" width="80"/>
    <el-table-column label="输入提示" prop="placeholder" min-width="160"/>
    <el-table-column label="备注" prop="remark" min-width="120"/>
    <el-table-column label="创建时间" prop="createTime" width="160">
      <template #default="{row}">{{ parseTime(row.createTime) }}</template>
    </el-table-column>
    <el-table-column label="更新时间" prop="updateTime" width="160">
      <template #default="{row}">{{ parseTime(row.updateTime) }}</template>
    </el-table-column>
    <el-table-column label="操作" fixed="right" width="80">
      <template #default="{row}">
        <el-button link type="primary" v-if="!!row.id" icon="Edit" @click="handleUpdate(row)" title="编辑"/>
        <el-button link type="success" v-if="!row.id" icon="Plus" @click="handleSave(row)" title="添加"/>
        <el-button link type="danger" v-if="!!row.id" icon="Delete" @click="handleDelete(row)" title="删除"/>
      </template>
    </el-table-column>
  </el-table>

  <param-edit ref="editRef" @change="getList"/>
</template>

<script setup name="ApiDefParamList">
import {
  sql2apiDefinitionParamList,
  sql2apiDefinitionParamRemove,
  sql2apiDefinitionParamExtract,
  sql2apiDefinitionParamCreate
} from "@/api/apiDefinition";
import FieldType from "@/entity/enums/FieldType.json";
import FormType from "@/entity/enums/FormType.json";
import ParamEdit from "./paramEdit"

const props = defineProps({
  form: {
    type: Object,
  },
})

defineExpose({init});
const emit = defineEmits(["change"]);
const { proxy } = getCurrentInstance();

const dataList = ref([]);
const loading = ref(false);

const queryParams = ref({
  apiCode: undefined,
  fieldCode: undefined,
  fieldName: undefined,
});


watch(() => props.form, val => {
  init();
}, {immediate: true});


function init() {
  clear();
  if (!props || !props.form || !props.form.apiCode) {
    return;
  }
  queryParams.value.apiCode = props.form.apiCode;
  getList();
}

function clear() {
  dataList.value = [];
  queryParams.value = {};
}

/** 查询参数列表 */
function getList() {
  loading.value = true;
  sql2apiDefinitionParamList(queryParams.value).then(res => {
    dataList.value = res.data;
  }).finally(() => {
    loading.value = false;
  });
}

/** 搜索按钮操作 */
function handleQuery() {
  getList();
}

function handleExtract() {
  if (!props.form.apiCode) {
    proxy.$modal.msgWarning("请将【基础信息】和【SQL脚本】进行一次保存后，再维护参数列表！");
    return;
  }
  sql2apiDefinitionParamExtract({
    apiCode: props.form.apiCode,
    apiScriptAutocamel: props.form.apiScriptAutocamel,
    apiScript: props.form.apiScript
  }).then(res => {
    dataList.value = res.data;
  })
}

function handleAdd() {
  const row = {apiCode: queryParams.value.apiCode}
  proxy.$refs["editRef"].init(row);
}
function handleUpdate(row) {
  proxy.$refs["editRef"].init(row);
}
function handleSave(row) {
  sql2apiDefinitionParamCreate(row).then(res => {
    handleExtract();
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  proxy.$modal.confirm("是否确认删除 :\"" + row.fieldName + "\"？").then(() => {
    sql2apiDefinitionParamRemove({id: row.id}).then(res => {
      getList();
      proxy.$modal.msgSuccess("删除成功");
    })
  }).catch(() => {});
}

</script>

<style lang="scss" scoped>
.el-table {
  height: 480px;
}
</style>
