import request from '@/utils/request';


// 31. custom-report-列表
export function customDefinitionOptions(params) {
  return request({url: '/s2a/custom/definition/options', method: 'get', params});
}
// 32. custom-report-详情
export function customDefinitionInfo(params) {
  return request({url: '/s2a/custom/definition/info', method: 'get', params});
}
// 33. custom-report-执行
export function customDefinitionExec(params) {
  return request({url: '/s2a/custom/definition/exec', method: 'get', params});
}
// 34. custom-report-导出
export function customDefinitionExport(data) {
  return request({url: '/s2a/custom/definition/export', method: 'post', data});
}

