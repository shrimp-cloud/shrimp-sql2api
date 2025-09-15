import router, { constantRoutes } from '@/router'
import Layout from '@/layout/index'
import ParentView from '@/components/ParentView'
import InnerLink from '@/layout/components/InnerLink'
import {ElMessageBox} from "element-plus";
import {cas} from '~/env';

// 匹配views里面所有的.vue文件
const modules = import.meta.glob('./../../views/**/*.vue')
const menuNames = [];

const usePermissionStore = defineStore('permission', {
  state: () => ({
    routes: [],
    routeBtns: {},
    addRoutes: [],
    defaultRoutes: [],
    topbarRouters: [],
    sidebarRouters: []
  }),
  actions: {
    addRouteBtns(route, btns) {
      this.routeBtns[route] = btns
    },
    setRoutes(routes) {
      this.addRoutes = routes
      this.routes = constantRoutes.concat(routes)
    },
    setDefaultRoutes(routes) {
      this.defaultRoutes = constantRoutes.concat(routes)
    },
    setTopbarRoutes(routes) {
      this.topbarRouters = routes
    },
    setSidebarRouters(routes) {
      this.sidebarRouters = routes
    },
    generateRoutes() {
      return new Promise((resolve, reject) => {
        this.setRoutes(constantRoutes)
        this.setSidebarRouters(constantRoutes)
        this.setDefaultRoutes(constantRoutes)
        this.setTopbarRoutes(constantRoutes)
        resolve(constantRoutes)
      })
    }
  }
})

function filterChildren(childrenMap, lastRouter = false) {
  var children = []
  childrenMap.forEach((el, index) => {
    if (el.children && el.children.length) {
      if (el.component === 'ParentView' && !lastRouter) {
        el.children.forEach(c => {
          c.path = el.path + '/' + c.path
          if (c.children && c.children.length) {
            children = children.concat(filterChildren(c.children, c))
            return
          }
          children.push(c)
        })
        return
      }
    }
    if (lastRouter) {
      el.path = lastRouter.path + '/' + el.path
      if (el.children && el.children.length) {
        children = children.concat(filterChildren(el.children, el))
        return
      }
    }
    children = children.concat(el)
  })
  return children
}

export const loadView = (view) => {
  let res;
  for (const path in modules) {
    const dir = path.split('views/')[1].split('.vue')[0];
    if (dir === view) {
      res = () => modules[path]();
      break;
    }
  }
  return res;
}

export default usePermissionStore
