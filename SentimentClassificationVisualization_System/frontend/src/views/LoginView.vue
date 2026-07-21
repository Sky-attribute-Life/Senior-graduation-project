<template>
  <div class="login-page">
    <div class="login-panel">
      <div class="brand">
        <h1>网络舆情情感分类与可视化分析系统</h1>
        <p>舆情情感分析与可视化管理平台</p>
      </div>
      <a-form layout="vertical" :model="form" @finish="submit">
        <a-form-item label="账号" name="username" :rules="[{ required: true, message: '请输入账号' }]">
          <a-input v-model:value="form.username" size="large" />
        </a-form-item>
        <a-form-item label="密码" name="password" :rules="[{ required: true, message: '请输入密码' }]">
          <a-input-password v-model:value="form.password" size="large" />
        </a-form-item>
        <a-button type="primary" html-type="submit" size="large" block :loading="loading">登录</a-button>
        <a-button type="link" block class="register-link" @click="router.push('/register')">没有账号，去注册</a-button>
      </a-form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue';
import { message } from 'ant-design-vue';
import { useRouter } from 'vue-router';
import { authApi } from '../api/modules';

const router = useRouter();
const loading = ref(false);
const form = reactive({ username: 'admin', password: '123456' });

async function submit() {
  loading.value = true;
  try {
    const data = await authApi.login(form);
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify(data.user));
    router.push('/dashboard');
  } catch (error) {
    message.error(error.message || '登录失败');
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #eef2ff 0%, #f8fafc 48%, #ecfeff 100%);
}

.login-panel {
  width: min(420px, calc(100vw - 32px));
  padding: 32px;
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 18px 45px rgba(15, 23, 42, 0.08);
}

.brand h1 {
  margin: 0;
  font-size: 24px;
  line-height: 1.35;
}

.brand p {
  margin: 8px 0 28px;
  color: #64748b;
}

.register-link {
  margin-top: 8px;
  padding: 0;
}
</style>
