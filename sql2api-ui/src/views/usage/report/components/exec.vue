<template>
   <div>
     <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="68px" @submit.native.prevent>
       <el-form-item prop="apiCode" label="名称">
         <el-input v-model="api.apiName" disabled placeholder="请在左侧选择报表项" style="width: 160px"/>
       </el-form-item>
       <el-form-item v-for="item in api.params" :prop="item.fieldCode" :label="item.fieldName">

         <el-date-picker
             v-if="item.fieldFormType === 'DATE'"
             v-model="queryParams[item.fieldCode]"
             style='width: 128px'
             value-format="YYYY-MM-DD"
             type="date"
             :placeholder="item.placeholder || item.remark || item.fieldName"
             @keyup.enter="handleQuery"/>

         <el-date-picker
             v-if="item.fieldFormType === 'DATETIME'"
             v-model="queryParams[item.fieldCode]"
             style='width: 188px'
             value-format="YYYY-MM-DD HH:mm:ss"
             type="datetime"
             :placeholder="item.placeholder || item.remark || item.fieldName"
             @keyup.enter="handleQuery"/>

         <el-input-number
           v-if="item.fieldFormType === 'NUMBER'"
           v-model="queryParams[item.fieldCode]"
           :placeholder="item.placeholder || item.remark || item.fieldName"
           clearable
           :style="{width: (item.width || 120)+'px'}"
           @keyup.enter="handleQuery"/>

         <el-input
           v-if="item.fieldFormType !== 'DATE' && item.fieldFormType !== 'DATETIME' && item.fieldFormType !== 'NUMBER'"
           v-model="queryParams[item.fieldCode]"
           :placeholder="item.placeholder || item.remark || item.fieldName"
           clearable
           :style="{width: (item.width || 120)+'px'}"
           @keyup.enter="handleQuery"/>

       </el-form-item>
       <el-form-item>
         <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
       </el-form-item>
       <el-form-item style="float: right;">
         <el-button type="primary" plain icon="Download" @click="handleExport">导出</el-button>
       </el-form-item>
     </el-form>

     <el-table v-loading="loading" :data="dataList">
       <el-table-column
           v-for="item in api.results"
            :label="item.fieldName"
            :prop="item.fieldCode"
            :min-width="item.width || 120">
         <template #default="{row}">
           <div>
             <span v-if="item.fieldFromType === 'TEXT'">{{ row[item.fieldCode] }}</span>
             <span v-if="item.fieldFromType === 'NUMBER'">{{ row[item.fieldCode] }}</span>
             <span v-if="item.fieldFromType === 'DATE'">{{ parseTime(row[item.fieldCode], '{y}-{m}-{d}') }}</span>
             <span v-if="item.fieldFromType === 'DATETIME'">{{ parseTime(row[item.fieldCode]) }}</span>
             <span v-if="item.fieldFromType === 'IMAGE'">
               <el-image style='width: 25px; height: 25px' :src='row[item.fieldCode]' :preview-src-list=[row[item.fieldCode]]></el-image>
             </span>

             <span v-if="
               item.fieldFromType !== 'TEXT' &&
               item.fieldFromType !== 'NUMBER' &&
               item.fieldFromType !== 'DATE' &&
               item.fieldFromType !== 'DATETIME' &&
               item.fieldFromType !== 'IMAGE' ">
                 {{ row[item.fieldCode] }}
             </span>

           </div>
         </template>
       </el-table-column>
     </el-table>
     <pagination
         v-show="total > 0"
         :total="total"
         :pageSizes="[10,20,50,100,300,1000]"
         v-model:page="queryParams.current"
         v-model:limit="queryParams.size"
         @pagination="getList"/>
   </div>
</template>

<script setup name="ReportExec">
import {customDefinitionInfo, customDefinitionExec} from "@/api/apiCommon";
import {postDownload} from "@/utils/request";

defineExpose({init});
const { proxy } = getCurrentInstance();
const dataList = ref([]);
const loading = ref(false);
const total = ref(0);
const api = ref({});

const queryParams = ref({
  current: 1,
  size: 20,
  apiCode: undefined,
});

function init(row) {
  queryParams.value.apiCode = row.apiCode;
  customDefinitionInfo({apiCode: queryParams.value.apiCode}).then(res => {
    api.value = res.data;
    handleQuery();
  })
}


/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.current = 1;
  getList();
}

/** 查询参数列表 */
function getList() {
  if (!queryParams.value.apiCode) {
    return;
  }
  loading.value = true;
  const param = JSON.parse(JSON.stringify(queryParams.value));
  if (api.value.resultType !== 'PAGE') {
    param.current = undefined;
    param.size = undefined;
  }
  customDefinitionExec(param).then(res => {
    if (api.value.resultType === 'LIST') {
      dataList.value = res.data;
      total.value = 0;
    }
    if (api.value.resultType === 'PAGE') {
      const data = res.data;
      dataList.value = data.rows;
      total.value = data.total;
    }
  }).finally(() => {
    loading.value = false;
  });
}

function handleExport() {
  if (!dataList.value || dataList.value.length === 0) {
    proxy.$modal.msgError("请先查询，有结果了之后再执行导出！");
    return;
  }
  const param = JSON.parse(JSON.stringify(queryParams.value));
  const filename = api.value.apiName + "_" + new Date().getTime() + ".xlsx";
  postDownload('/s2a/custom/definition/export', param, filename);
}

</script>
