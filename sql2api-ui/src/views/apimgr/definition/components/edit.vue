<template>
  <el-dialog :title="title" v-model="open" width="90%">
    <el-form ref="editRef" :model="form" :rules="rules" label-width="96px">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="API 分组" prop="groupCode">
            <el-select v-model="form.groupCode" placeholder="API分组" filterable style="width: 160px">
              <el-option v-for="item in groupOptions" :key="item.groupCode" :label="item.groupName" :value="item.groupCode" />
            </el-select>
          </el-form-item>
          <el-form-item label="API 编码" prop="apiCode">
            <el-input v-model="form.apiCode" disabled placeholder="将自动生成!" />
          </el-form-item>
          <el-form-item label="API 名称" prop="apiName">
            <el-input v-model="form.apiName" placeholder="请输入API 名称" />
          </el-form-item>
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
          <el-form-item label="排序" prop="sort">
            <el-input v-model="form.sort" type="number" placeholder="请输入排序" />
          </el-form-item>
          <el-form-item label="备注" prop="remark">
            <el-input v-model="form.remark" placeholder="请输入备注" />
          </el-form-item>
          <el-form-item label="启用" prop="enableFlag">
            <el-radio-group v-model="form.enableFlag">
              <el-radio-button v-for="item in Boolean" :key="item.key" :label="item.label" :value="item.value" />
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="18">

        </el-col>
      </el-row>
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
import { sql2apiGroupOptions} from "@/api/apiGroup";
import {sql2apiDefinitionDetail, sql2apiDefinitionCreate, sql2apiDefinitionUpdate} from "@/api/apiDefinition";
import Boolean from "@/entity/enums/Boolean.json"
import Method from "@/entity/enums/Method.json"
import ReturnType from "@/entity/enums/ReturnType.json"

defineExpose({init});
const emit = defineEmits(["change"]);
const { proxy } = getCurrentInstance();
const open = ref(false);
const title = ref("");
const groupOptions = ref([]);
const form = ref({});
const rules = ref({
  groupCode: [{ required: true, message: "API 分组编码 不能为空", trigger: "blur"}],
  apiName: [{ required: true, message: "API 名称 不能为空", trigger: "blur"}],
  apiMethod: [{ required: true, message: "API 方法 不能为空", trigger: "blur"}],
  apiUri: [{ required: true, message: "API 路径 不能为空", trigger: "blur"}],
  resultType: [{ required: true, message: "返回值类型 不能为空", trigger: "blur"}],
  enableFlag: [{ required: true, message: "启用状态 不能为空", trigger: "blur"}],
  humpConversionSwitch: [{ required: true, message: "驼峰转换开关 不能为空", trigger: "blur"}],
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
    form.value.humpConversionSwitch = 1;
    form.value.sort = 99;
  } else {
    sql2apiDefinitionDetail({id: row.id}).then(res => {
      form.value = res.data;
      open.value = true;
      title.value = "修改";
    });
  }
  getApiGroupOptions();
}

function getApiGroupOptions() {
  sql2apiGroupOptions().then(res => {
    groupOptions.value = res.data;
  });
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
