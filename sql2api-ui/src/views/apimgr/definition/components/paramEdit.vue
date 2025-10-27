<template>
  <el-dialog :title="title" v-model="open" width="660px">
    <el-form ref="editRef" :model="form" :rules="rules" label-width="80px">

      <el-form-item label="接口编码" prop="apiCode">
        <el-input v-model="form.apiCode" disabled/>
      </el-form-item>
      <el-form-item label="字段编码" prop="fieldCode">
        <el-input v-model="form.fieldCode" placeholder="请输入 字段编码" />
      </el-form-item>
      <el-form-item label="字段名称" prop="fieldName">
        <el-input v-model="form.fieldName" placeholder="请输入 字段名称" />
      </el-form-item>
      <el-form-item label="参数类型" prop="fieldType">
        <el-radio-group v-model="form.fieldType" placeholder="请选择 参数类型" clearable filterable style="width: 660px">
          <el-radio-button v-for="item in FieldType" :key="item.value" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
      <el-form-item label="表单类型" prop="fieldFormType">
        <el-radio-group v-model="form.fieldFormType" placeholder="请选择 表单类型" clearable filterable style="width: 660px">
          <el-radio-button v-for="item in FormType" :key="item.value" :label="item.label" :value="item.value" />
        </el-radio-group>
      </el-form-item>
      <el-form-item label="宽度" prop="width">
        <el-input v-model="form.width" type="number" placeholder="请输入宽度" />
      </el-form-item>
      <el-form-item label="输入提示" prop="placeholder">
        <el-input v-model="form.placeholder" placeholder="请输入 输入提示" />
      </el-form-item>
      <el-form-item label="排序" prop="sort">
        <el-input v-model="form.sort" type="number" placeholder="请输入 排序" />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" placeholder="请输入备注" />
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

<script setup name="ApiDefParamEdit">
import { sql2apiDefinitionParamCreate, sql2apiDefinitionParamUpdate} from "@/api/apiDefinition";
import FormType from "@/entity/enums/FormType.json";
import FieldType from "@/entity/enums/FieldType.json";

defineExpose({init});
const emit = defineEmits(["change"]);
const { proxy } = getCurrentInstance();
const open = ref(false);
const title = ref("");
const form = ref({});
const rules = ref({
  apiCode: [{ required: true, message: "接口编码 不能为空", trigger: "blur"}],
  fieldCode: [{ required: true, message: "字段编码 不能为空", trigger: "blur"}],
  fieldName: [{ required: true, message: "字段名称 不能为空", trigger: "blur"}],
  fieldType: [{ required: true, message: "参数类型 不能为空", trigger: "blur"}],
  fieldFormType: [{ required: true, message: "表单类型 不能为空", trigger: "blur"}],
  width: [{ required: true, message: "宽度 不能为空", trigger: "blur"}],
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
  form.value = JSON.parse(JSON.stringify(row)) ;
  if (form.value.sort === undefined) {
    form.value.sort = 99;
  }
  if (!form.value.fieldType) {
    form.value.fieldType = 'String';
  }
  if (form.value.width === undefined) {
    form.value.width = 120;
  }
  title.value = (!row || !row.id) ? "添加": "修改";
  open.value = true;
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["editRef"].validate(valid => {
    if (valid) {
      if (form.value.id) {
        sql2apiDefinitionParamUpdate(form.value).then(res => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          emit("change", true);
        });
      } else {
        sql2apiDefinitionParamCreate(form.value).then(res => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          emit("change", true);
        });
      }
    }
  });
}
</script>

