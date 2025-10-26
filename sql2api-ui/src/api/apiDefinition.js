import request from '@/utils/request';

// 1. 接口定义-分页
export function sql2apiDefinitionPage(params) {
  return request({url: '/s2a/sql2api/definition/page', method: 'get', params});
}
// 2. 接口定义-详情
export function sql2apiDefinitionDetail(params) {
  return request({url: '/s2a/sql2api/definition/detail', method: 'get', params});
}
// 3. 接口定义-新建
export function sql2apiDefinitionCreate(data) {
  return request({url: '/s2a/sql2api/definition/create', method: 'post', data});
}
// 4. 接口定义-更新
export function sql2apiDefinitionUpdate(data) {
  return request({url: '/s2a/sql2api/definition/update', method: 'post', data});
}
// 5. 接口定义-删除
export function sql2apiDefinitionRemove(data) {
  return request({url: '/s2a/sql2api/definition/remove', method: 'post', data});
}

export function sql2apiDefinitionTest(data) {
  return request({url: '/s2a/sql2api/definition/test', method: 'post', data});
}

// 6. 接口定义-历史分页
export function sql2apiDefinitionHisPage(params) {
  return request({url: '/s2a/sql2api/definition/his/page', method: 'get', params});
}
// 7. 接口定义-历史详情
export function sql2apiDefinitionHisDetail(params) {
  return request({url: '/s2a/sql2api/definition/his/detail', method: 'get', params});
}
// 1. 接口定义-参数-列表
export function sql2apiDefinitionParamList(params) {
  return request({url: '/s2a/sql2api/definition/param/list', method: 'get', params});
}
// 2. 接口定义-参数-新建
export function sql2apiDefinitionParamCreate(data) {
  return request({url: '/s2a/sql2api/definition/param/create', method: 'post', data});
}
// 3. 接口定义-参数-更新
export function sql2apiDefinitionParamUpdate(data) {
  return request({url: '/s2a/sql2api/definition/param/update', method: 'post', data});
}
// 4. 接口定义-参数-删除
export function sql2apiDefinitionParamRemove(data) {
  return request({url: '/s2a/sql2api/definition/param/remove', method: 'post', data});
}
// 5. 接口定义-参数-分析
export function sql2apiDefinitionParamExtract(data) {
  return request({url: '/s2a/sql2api/definition/param/extract', method: 'post', data});
}


// 1. 接口定义-结果集-列表
export function sql2apiDefinitionResultList(params) {
  return request({url: '/s2a/sql2api/definition/result/list', method: 'get', params});
}
// 2. 接口定义-结果集-新建
export function sql2apiDefinitionResultCreate(data) {
  return request({url: '/s2a/sql2api/definition/result/create', method: 'post', data});
}
// 3. 接口定义-结果集-更新
export function sql2apiDefinitionResultUpdate(data) {
  return request({url: '/s2a/sql2api/definition/result/update', method: 'post', data});
}
// 4. 接口定义-结果集-删除
export function sql2apiDefinitionResultRemove(data) {
  return request({url: '/s2a/sql2api/definition/result/remove', method: 'post', data});
}
// 5. 接口定义-结果集-分析
export function sql2apiDefinitionResultExtract(data) {
  return request({url: '/s2a/sql2api/definition/result/extract', method: 'post', data});
}
