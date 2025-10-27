<template>
   <div class="app-container">
     <el-row :gutter="20">
       <el-col :span="4">
         <report @select="selectReport"/>
       </el-col>
       <el-col :span="20">
         <exec ref="execRef" />
       </el-col>
     </el-row>
   </div>
</template>

<script setup name="ReportExec">
import Report from "./components/report"
import Exec from "./components/exec"

const { proxy } = getCurrentInstance();

function selectReport(row) {
  proxy.$refs["execRef"].init(row);
}

</script>
