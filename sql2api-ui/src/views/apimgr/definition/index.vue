<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" @submit.native.prevent>
      <el-form-item prop="groupCode">
        <el-input v-model="queryParams.groupCode" placeholder="API 分组编码" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiCode">
        <el-input v-model="queryParams.apiCode" placeholder="API 编码" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiName">
        <el-input v-model="queryParams.apiName" placeholder="API 名称" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiMethod">
        <el-input v-model="queryParams.apiMethod" placeholder="API 方法" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiUri">
        <el-input v-model="queryParams.apiUri" placeholder="API 路径" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="resultType">
        <el-input v-model="queryParams.resultType" placeholder="返回值类型,OBJECT/LIST/PAGE" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="enableFlag">
        <el-input v-model="queryParams.enableFlag" placeholder="启用状态" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="humpConversionSwitch">
        <el-input v-model="queryParams.humpConversionSwitch" placeholder="驼峰转换开关" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="remark">
        <el-input v-model="queryParams.remark" placeholder="备注" clearable style="width: 120px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="是否" prop="userDefine">
        <el-select v-model="queryParams.userDefine" placeholder="是否" clearable filterable style="width: 120px" @change="handleQuery">
          <el-option v-for="item in BOOLEAN" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
      <el-form-item style="float: right;">
        <el-button type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
      </el-form-item>
    </el-form>
    <el-table v-loading="loading" :data="dataList">
      <el-table-column label="ID" prop="id" width="60" />
      <el-table-column label="API 分组编码" prop="groupCode" min-width="120"/>
      <el-table-column label="API 编码" prop="apiCode" min-width="120"/>
      <el-table-column label="API 名称" prop="apiName" min-width="120"/>
      <el-table-column label="API 方法" prop="apiMethod" min-width="120"/>
      <el-table-column label="API 路径" prop="apiUri" min-width="120"/>
      <el-table-column label="返回值类型,OBJECT/LIST/PAGE" prop="resultType" min-width="120"/>
      <el-table-column label="启用状态" prop="enableFlag" min-width="120"/>
      <el-table-column label="驼峰转换开关" prop="humpConversionSwitch" min-width="120"/>
      <el-table-column label="排序" prop="sort" min-width="120"/>
      <el-table-column label="创建时间" prop="createTime" width="160">
        <template #default="{row}">{{ parseTime(row.createTime) }}</template>
      </el-table-column>
      <el-table-column label="创建人" prop="createBy" min-width="120"/>
      <el-table-column label="更新时间" prop="updateTime" width="160">
        <template #default="{row}">{{ parseTime(row.updateTime) }}</template>
      </el-table-column>
      <el-table-column label="更新人" prop="updateBy" min-width="120"/>
      <el-table-column label="备注" prop="remark" min-width="120"/>
      <el-table-column label="操作" fixed="right" width="80">
        <template #default="{row}">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(row)" title="编辑"/>
          <el-button link type="danger" icon="Delete" @click="handleDelete(row)" title="删除"/>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      v-model:page="queryParams.current"
      v-model:limit="queryParams.size"
      @pagination="getList"
    />
    <edit ref="editRef" @change="getList"/>
  </div>
</template>

<script setup name="ApiDefinition">
import { apiDefinitionPage, apiDefinitionRemove} from "@/api/apiDefinition";
import Edit from "./components/edit"

const { proxy } = getCurrentInstance();

const { BOOLEAN } = proxy.useDict("BOOLEAN");
const dataList = ref([]);
const loading = ref(false);
const total = ref(0);

const queryParams = ref({
  current: 1,
  size: 20,
  groupCode: undefined,
  apiCode: undefined,
  apiName: undefined,
  apiMethod: undefined,
  apiUri: undefined,
  resultType: undefined,
  enableFlag: undefined,
  humpConversionSwitch: undefined,
  remark: undefined,
});

function init() {
  getList();
}

/** 查询参数列表 */
function getList() {
  loading.value = true;
  apiDefinitionPage(queryParams.value).then(res => {
    const data = res.data;
    dataList.value = data.rows;
    total.value = data.total;
  }).finally(() => {
    loading.value = false;
  });
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.current = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  handleQuery();
}

function handleAdd() {
  proxy.$refs["editRef"].init();
}
function handleUpdate(row) {
  proxy.$refs["editRef"].init(row);
}

/** 删除按钮操作 */
function handleDelete(row) {
  proxy.$modal.confirm('是否确认删除 :"' + row.id + '"？').then(() => {
    apiDefinitionRemove({id: row.id}).then(res => {
      getList();
      proxy.$modal.msgSuccess("删除成功");
    })
  }).catch(() => {});
}

init();
</script>
