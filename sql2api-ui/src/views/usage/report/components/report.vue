<template>
  <el-form :model="queryParams" ref="queryRef" :inline="true">
    <el-form-item prop="keyword" style="width: 100%">
      <el-input v-model="queryParams.keyword" placeholder="查询报表" clearable style="width: 100%" @input="handleFilter"/>
    </el-form-item>
  </el-form>
  <el-table
      ref="tableRef"
      v-loading="loading"
      highlight-current-row
      :data="displayDataList"
      @row-click="handleSelect"
      :show-header="false">
    <el-table-column label="应用" min-width="160">
      <template #default="{row}">
        <el-tooltip class="box-item" effect="dark" :content="row.displayName" placement="right">
          {{ row.displayName }}
        </el-tooltip>
      </template>
    </el-table-column>
  </el-table>
</template>

<script setup name="ReportSelect">
import {customDefinitionOptions} from "@/api/apiCommon";

const { proxy } = getCurrentInstance();
const emit = defineEmits(['select']);
const dataList = ref([]);
const displayDataList = ref([]);
const loading = ref(true);
const currentRow = ref({});

const queryParams = ref({
  keyword: undefined,
});

function getList() {
  loading.value = true;
  customDefinitionOptions({}).then(res => {
    dataList.value = res.data;
    if (dataList.value.length > 0) {
      for (const e of dataList.value) {
        e.displayName = e.apiName;
      }
      handleFilter();
      if (!currentRow.value) {
        currentRow.value = dataList.value[0];
        proxy.$refs["tableRef"].setCurrentRow(currentRow.value);
        handleSelect(currentRow.value);
      }
    }
  }).finally(() => {
    loading.value = false;
  });
}

function handleFilter() {
  displayDataList.value = [];
  const keyword = queryParams.value.keyword;
  for (const data of dataList.value) {
    if (!keyword || (data.displayName.indexOf(keyword) > -1)) {
      displayDataList.value.push(data);
    }
  }
}
function handleSelect(row) {
  currentRow.value = row;
  emit("select", currentRow.value);
}
getList();
</script>
