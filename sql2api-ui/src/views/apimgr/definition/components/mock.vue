<template>
  <div>
    <el-form-item label="Mock开关" prop="mockStatus">
      <el-radio-group v-model="form.mockStatus">
        <el-radio-button v-for="item in Switch" :key="item.key" :label="item.label" :value="item.value" />
      </el-radio-group>
    </el-form-item>
    <el-form-item label="Mock数据" prop="mockData" v-if="form.mockStatus">
      <monaco-editor v-model="form.mockData" language="json" placeholder="请输入 Mock 数据" height="240px"/>
    </el-form-item>
  </div>
</template>

<script setup lang="ts">
import MonacoEditor from '@/components/MonacoEditor'
import Switch from "@/entity/enums/Switch.json"

const props = defineProps({
  form: {
    type: Object,
  },
})

</script>
