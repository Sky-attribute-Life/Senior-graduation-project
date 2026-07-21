<template>
  <a-layout class="layout">
    <a-layout-sider v-model:collapsed="collapsed" collapsible>
      <div class="logo">舆情分析</div>
      <a-menu theme="dark" mode="inline" :selectedKeys="[route.path]">
        <a-menu-item v-for="item in menuItems" :key="item.path" @click="router.push(item.path)">
          <template #icon><component :is="item.icon" /></template>
          <span>{{ item.title }}</span>
        </a-menu-item>
      </a-menu>
    </a-layout-sider>
    <a-layout>
      <a-layout-header class="header">
        <a-button type="text" @click="collapsed = !collapsed">
          <MenuFoldOutlined />
        </a-button>
        <a-space>
          <a-tag color="blue">{{ user?.nickname || user?.username || '用户' }}</a-tag>
          <a-button @click="logout">退出登录</a-button>
        </a-space>
      </a-layout-header>
      <a-layout-content class="content">
        <router-view />
      </a-layout-content>
    </a-layout>
  </a-layout>
</template>

<script setup>
import { computed, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import {
  DashboardOutlined,
  DatabaseOutlined,
  FundProjectionScreenOutlined,
  AlertOutlined,
  FileTextOutlined,
  TeamOutlined,
  SafetyCertificateOutlined,
  UserOutlined,
  MenuFoldOutlined
} from '@ant-design/icons-vue';
import { modules } from '../router';

const router = useRouter();
const route = useRoute();
const collapsed = ref(false);
const user = JSON.parse(localStorage.getItem('user') || '{}');
const iconMap = {
  dashboard: DashboardOutlined,
  'opinion-data': DatabaseOutlined,
  'data-sources': DatabaseOutlined,
  sentiments: FundProjectionScreenOutlined,
  'warning-rules': AlertOutlined,
  'warning-info': AlertOutlined,
  'opinion-reports': FileTextOutlined,
  users: TeamOutlined,
  roles: SafetyCertificateOutlined,
  permissions: SafetyCertificateOutlined,
  profile: UserOutlined
};
const menuItems = computed(() => modules.map((item) => ({ ...item, icon: iconMap[item.key] })));

function logout() {
  localStorage.clear();
  router.push('/login');
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
}

.logo {
  height: 56px;
  display: flex;
  align-items: center;
  padding: 0 18px;
  color: #fff;
  font-weight: 700;
  letter-spacing: 0;
}

.header {
  height: 56px;
  padding: 0 16px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-bottom: 1px solid #edf0f5;
}

.content {
  padding: 20px;
}
</style>
