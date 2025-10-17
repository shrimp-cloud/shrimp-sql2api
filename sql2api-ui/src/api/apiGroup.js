import request from '@/utils/request';

// 1. 接口分类-分页
export function sql2apiGroupPage(params) {
  return request({url: '/s2a/sql2api/group/page', method: 'get', params});
}
// 2. 接口分类-详情
export function sql2apiGroupDetail(params) {
  return request({url: '/s2a/sql2api/group/detail', method: 'get', params});
}
// 3. 接口分类-新建
export function sql2apiGroupCreate(data) {
  return request({url: '/s2a/sql2api/group/create', method: 'post', data});
}
// 4. 接口分类-更新
export function sql2apiGroupUpdate(data) {
  return request({url: '/s2a/sql2api/group/update', method: 'post', data});
}
// 5. 接口分类-删除
export function sql2apiGroupRemove(data) {
  return request({url: '/s2a/sql2api/group/remove', method: 'post', data});
}
// 6. 接口分组-选项
export function sql2apiGroupOptions(params) {
  return request({url: '/s2a/sql2api/group/options', method: 'get', params});
}

