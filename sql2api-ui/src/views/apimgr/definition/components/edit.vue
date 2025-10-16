<template>
  <el-dialog :title="title" v-model="open" width="1080px">
    <el-form ref="editRef" :model="form" :rules="rules" label-width="80px">
      <el-form-item label="API 分组编码" prop="groupCode">
        <el-input v-model="form.groupCode" placeholder="请输入API 分组编码" />
      </el-form-item>
      <el-form-item label="API 编码" prop="apiCode">
        <el-input v-model="form.apiCode" placeholder="请输入API 编码" />
      </el-form-item>
      <el-form-item label="API 名称" prop="apiName">
        <el-input v-model="form.apiName" placeholder="请输入API 名称" />
      </el-form-item>
      <el-form-item label="API 方法" prop="apiMethod">
        <el-input v-model="form.apiMethod" placeholder="请输入API 方法" />
      </el-form-item>
      <el-form-item label="API 路径" prop="apiUri">
        <el-input v-model="form.apiUri" placeholder="请输入API 路径" />
      </el-form-item>
      <el-form-item label="返回值类型,OBJECT/LIST/PAGE" prop="resultType">
        <el-input v-model="form.resultType" placeholder="请输入返回值类型,OBJECT/LIST/PAGE" />
      </el-form-item>
      <el-form-item label="启用状态" prop="enableFlag">
        <el-input v-model="form.enableFlag" type="number" placeholder="请输入启用状态" />
      </el-form-item>
      <el-form-item label="驼峰转换开关" prop="humpConversionSwitch">
        <el-input v-model="form.humpConversionSwitch" type="number" placeholder="请输入驼峰转换开关" />
      </el-form-item>
      <el-form-item label="排序" prop="sort">
        <el-input v-model="form.sort" type="number" placeholder="请输入排序" />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" placeholder="请输入备注" />
      </el-form-item>
      <el-form-item label="是否" prop="userDefine">
        <el-select v-model="form.userDefine" placeholder="是否" clearable filterable style="width: 120px">
          <el-option v-for="item in BOOLEAN" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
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
import {apiDefinitionInfo, apiDefinitionCreate, apiDefinitionUpdate} from "@/api/apiDefinition";

defineExpose({init});
const emit = defineEmits(["change"]);
const { proxy } = getCurrentInstance();
const { BOOLEAN } = proxy.useDict("BOOLEAN");
const open = ref(false);
const title = ref("");
const form = ref({});
const rules = ref({
  groupCode: [{ required: true, message: "API 分组编码 不能为空", trigger: "blur"}],
  apiCode: [{ required: true, message: "API 编码 不能为空", trigger: "blur"}],
  apiName: [{ required: true, message: "API 名称 不能为空", trigger: "blur"}],
  apiMethod: [{ required: true, message: "API 方法 不能为空", trigger: "blur"}],
  apiUri: [{ required: true, message: "API 路径 不能为空", trigger: "blur"}],
  resultType: [{ required: true, message: "返回值类型,OBJECT/LIST/PAGE 不能为空", trigger: "blur"}],
  enableFlag: [{ required: true, message: "启用状态 不能为空", trigger: "blur"}],
  humpConversionSwitch: [{ required: true, message: "驼峰转换开关 不能为空", trigger: "blur"}],
  sort: [{ required: true, message: "排序 不能为空", trigger: "blur"}],
  remark: [{ required: true, message: "备注 不能为空", trigger: "blur"}],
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
    form.value.sort = 99;
  } else {
    apiDefinitionInfo({id: row.id}).then(res => {
      form.value = res.data;
      open.value = true;
      title.value = "修改";
    });
  }
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["editRef"].validate(valid => {
    if (valid) {
      if (form.value.id) {
        apiDefinitionUpdate(form.value).then(res => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          emit("change", true);
        });
      } else {
        apiDefinitionCreate(form.value).then(res => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          emit("change", true);
        });
      }
    }
  });
}
</script>
