<template>
  <el-dialog :title="title" v-model="open" width="1200px">
    <el-form ref="editRef" :model="form" :rules="rules" label-width="96px">
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="基础信息" name="basic">
          <basic ref="basicRef" v-model:form="form" v-model:rules="rules" />
        </el-tab-pane>
        <el-tab-pane label="SQL脚本" name="sql">
          <sql ref="sqlRef" v-model:form="form" v-model:rules="rules" />
        </el-tab-pane>
        <el-tab-pane label="请求参数" name="param">
          <param-list ref="paramRef" v-model:form="form" />
        </el-tab-pane>
        <el-tab-pane label="返回结果集" name="result">
          <result-list ref="resultRef" v-model:form="form" />
        </el-tab-pane>
        <el-tab-pane label="Mock" name="mock">
          <mock ref="mockRef" v-model:form="form" />
        </el-tab-pane>
      </el-tabs>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup name="ApiDefinitionEdit">
import {sql2apiDefinitionDetail, sql2apiDefinitionCreate, sql2apiDefinitionUpdate} from "@/api/apiDefinition";

import Basic from "./basic"
import Sql from "./sql"
import ParamList from "./paramList"
import ResultList from "./resultList"
import Mock from "./mock"

defineExpose({init});
const emit = defineEmits(["change"]);
const { proxy } = getCurrentInstance();
const open = ref(false);
const title = ref("");

const activeName = ref('basic')

const form = ref({});
const rules = ref({
  groupCode: [{ required: true, message: "API 分组编码 不能为空", trigger: "blur"}],
  apiName: [{ required: true, message: "API 名称 不能为空", trigger: "blur"}],
  apiMethod: [{ required: true, message: "API 方法 不能为空", trigger: "blur"}],
  apiUri: [{ required: true, message: "API 路径 不能为空", trigger: "blur"}],
  resultType: [{ required: true, message: "返回值类型 不能为空", trigger: "blur"}],
  enableFlag: [{ required: true, message: "启用状态 不能为空", trigger: "blur"}],
  apiScript: [{ required: true, message: "数据脚本 不能为空", trigger: "blur"}],
  apiScriptCount: [{ required: true, message: "数据Count脚本 不能为空", trigger: "blur"}],
  apiScriptAutocamel: [{ required: true, message: "驼峰转换开关 不能为空", trigger: "blur"}],
  apiScriptCountSwitch: [{ required: true, message: "独立Count 不能为空", trigger: "blur"}],
  mockStatus: [{ required: true, message: "Mock开关 不能为空", trigger: "blur"}],
  mockData: [{ required: true, message: "Mock数据 不能为空", trigger: "blur"}],
  sort: [{ required: true, message: "排序 不能为空", trigger: "blur"}],
})

/** 表单重置 */
function reset() {
  form.value = {};
  proxy.resetForm("editRef");
}

/** 取消按钮 */
function cancel() {
  open.value = false;
  reset();
}

// 新增/修改按钮操作
function init(row) {
  reset();
  if (!row || !row.id) {
    open.value = true;
    title.value = "添加";
    form.value.groupCode = 'default';
    form.value.apiMethod = 'GET';
    form.value.resultType = 'LIST';
    form.value.enableFlag = 1;
    form.value.apiScriptAutocamel = 1;
    form.value.apiScriptCountSwitch = 0;
    form.value.mockStatus = 0;
    form.value.sort = 99;
    nextTick(() => {
      proxy.$refs["basicRef"].init();
      proxy.$refs["sqlRef"].init();
    })
  } else {
    sql2apiDefinitionDetail({id: row.id}).then(res => {
      form.value = res.data;
      open.value = true;
      title.value = "修改";
      nextTick(() => {
        proxy.$refs["basicRef"].init();
        proxy.$refs["sqlRef"].init();
        proxy.$refs["paramRef"].init();
        proxy.$refs["resultRef"].init();
      })
    });
  }
}


/** 提交按钮 */
function submitForm() {
  proxy.$refs["editRef"].validate(valid => {
    if (valid) {
      if (form.value.id) {
        sql2apiDefinitionUpdate(form.value).then(res => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          emit("change", true);
        });
      } else {
        sql2apiDefinitionCreate(form.value).then(res => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          emit("change", true);
        });
      }
    }
  });
}
</script>
