import { createRouter, createWebHashHistory } from 'vue-router';
import LoginView from '../views/LoginView.vue';
import RegisterView from '../views/RegisterView.vue';
import MainLayout from '../views/MainLayout.vue';
import DashboardView from '../views/DashboardView.vue';
import CrudPage from '../views/CrudPage.vue';
import SentimentView from '../views/SentimentView.vue';
import ProfileView from '../views/ProfileView.vue';

export const modules = [
  { key: 'dashboard', path: '/dashboard', title: '数据看板', component: DashboardView },
  { key: 'opinion-data', path: '/opinion-data', title: '舆情数据采集', base: '/opinion-data', component: CrudPage },
  { key: 'data-sources', path: '/data-sources', title: '数据来源管理', base: '/data-sources', component: CrudPage },
  { key: 'sentiments', path: '/sentiments', title: '情感分类分析', component: SentimentView },
  { key: 'warning-rules', path: '/warning-rules', title: '预警规则配置', base: '/warning-rules', component: CrudPage },
  { key: 'warning-info', path: '/warning-info', title: '预警信息管理', base: '/warning-info', component: CrudPage },
  { key: 'opinion-reports', path: '/opinion-reports', title: '舆情信息管理', base: '/opinion-reports', component: CrudPage },
  { key: 'users', path: '/users', title: '用户管理', base: '/users', component: CrudPage },
  { key: 'roles', path: '/roles', title: '角色管理', base: '/roles', component: CrudPage },
  { key: 'permissions', path: '/permissions', title: '权限管理', base: '/permissions', component: CrudPage },
  { key: 'profile', path: '/profile', title: '个人信息', component: ProfileView }
];

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/', redirect: '/dashboard' },
    { path: '/login', component: LoginView },
    { path: '/register', component: RegisterView },
    {
      path: '/',
      component: MainLayout,
      children: modules.map((item) => ({
        path: item.path.replace('/', ''),
        component: item.component,
        meta: item
      }))
    }
  ]
});

router.beforeEach((to) => {
  if (to.path !== '/login' && to.path !== '/register' && !localStorage.getItem('token')) return '/login';
  return true;
});

export default router;
