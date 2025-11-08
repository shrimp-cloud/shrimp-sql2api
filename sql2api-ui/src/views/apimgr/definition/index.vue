<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" @submit.native.prevent>
      <el-form-item prop="groupCode">
        <el-select v-model="queryParams.groupCode" placeholder="API分组" clearable filterable style="width: 160px" @change="handleQuery">
          <el-option v-for="item in groupOptions" :key="item.groupCode" :label="item.groupName" :value="item.groupCode" />
        </el-select>
      </el-form-item>
      <el-form-item prop="apiCode">
        <el-input v-model="queryParams.apiCode" placeholder="API编码, 模糊搜索" clearable style="width: 160px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiName">
        <el-input v-model="queryParams.apiName" placeholder="API名称, 模糊搜索" clearable style="width: 160px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="apiMethod">
        <el-select v-model="queryParams.apiMethod" placeholder="请求方法" clearable filterable style="width: 120px" @change="handleQuery">
          <el-option v-for="item in Method" :key="item.key" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item prop="apiUri">
        <el-input v-model="queryParams.apiUri" placeholder="API路径, 模糊搜索" clearable style="width: 160px" @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item prop="enableFlag">
        <el-select v-model="queryParams.enableFlag" placeholder="启用" clearable filterable style="width: 120px" @change="handleQuery">
          <el-option v-for="item in Boolean" :key="item.value" :label="item.label" :value="item.value" />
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
      <el-table-column label="API分组" prop="groupName" min-width="120"/>
      <el-table-column label="API编码" prop="apiCode" min-width="120"/>
      <el-table-column label="API名称" prop="apiName" min-width="120"/>
      <el-table-column label="API方法" prop="apiMethod" width="80">
        <template #default="{row}"><dict-tag :options="Method" :value="row.apiMethod"/></template>
      </el-table-column>
      <el-table-column label="API路径" prop="apiUri" min-width="160">
        <template #default="{row}"><el-tag type="info">/sa</el-tag>{{row.apiUri}}</template>
      </el-table-column>
      <el-table-column label="返回类型" prop="resultType" width="80">
        <template #default="{row}"><dict-tag :options="ReturnType" :value="row.resultType"/></template>
      </el-table-column>
      <el-table-column label="参数" prop="paramCount" width="60"/>
      <el-table-column label="返回" prop="resultCount" width="60"/>
      <el-table-column label="启用" prop="enableFlag" width="80">
        <template #default="{row}"><dict-tag :options="Boolean" :value="row.enableFlag"/></template>
      </el-table-column>
      <el-table-column label="驼峰转换" prop="apiScriptAutocamel" width="80">
        <template #default="{row}"><dict-tag :options="Boolean" :value="row.apiScriptAutocamel"/></template>
      </el-table-column>
      <el-table-column label="Mock" prop="mockStatus" width="80">
        <template #default="{row}"><dict-tag :options="Boolean" :value="row.mockStatus"/></template>
      </el-table-column>
      <el-table-column label="排序" prop="sort" width="80" v-if="columns.sort.visible"/>
      <el-table-column label="备注" prop="remark" min-width="200" v-if="columns.remark.visible"/>
      <el-table-column label="修改人" prop="updateBy" width="100" v-if="columns.updateBy.visible"/>
      <el-table-column label="修改时间" prop="updateTime" width="160" v-if="columns.updateTime.visible">
        <template #default="{row}"><span>{{ parseTime(row.updateTime) }}</span></template>
      </el-table-column>
      <el-table-column label="创建人" prop="createBy" width="100" v-if="columns.createBy.visible"/>
      <el-table-column label="创建时间" prop="createTime" width="160" v-if="columns.createTime.visible">
        <template #default="{row}"><span>{{ parseTime(row.createTime) }}</span></template>
      </el-table-column>
      <el-table-column fixed="right" width="148">
        <template #header><table-setting v-model:columns="columns"/></template>
        <template #default="{row}">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(row)">编辑</el-button>
          <el-button link type="danger" icon="Delete" @click="handleDelete(row)">删除</el-button>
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
import { sql2apiGroupOptions} from "@/api/apiGroup";
import { sql2apiDefinitionPage, sql2apiDefinitionRemove} from "@/api/apiDefinition";
import Edit from "./components/edit"
import Boolean from "@/entity/enums/Boolean.json"
import Method from "@/entity/enums/Method.json"
import ReturnType from "@/entity/enums/ReturnType.json"

const { proxy } = getCurrentInstance();

const groupOptions = ref([]);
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
  enableFlag: undefined,
});


const columns = ref({
  sort: {label: "排序", visible: true},
  remark: {label: "备注", visible: true},
  updateBy: {label: "修改人", visible: false},
  updateTime: {label: "修改时间", visible: false},
  createBy: {label: "创建人", visible: false},
  createTime: {label: "创建时间", visible: false},
})

function init() {
  getList();
  getApiGroupOptions();
}

function getApiGroupOptions() {
  sql2apiGroupOptions().then(res => {
    groupOptions.value = res.data;
  });
}

/** 查询参数列表 */
function getList() {
  loading.value = true;
  sql2apiDefinitionPage(queryParams.value).then(res => {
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
    sql2apiDefinitionRemove({id: row.id}).then(res => {
      getList();
      proxy.$modal.msgSuccess("删除成功");
    })
  }).catch(() => {});
}

init();
</script>
