<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">个人信息</h2>
    </div>
    <a-card :bordered="false">
      <a-form layout="vertical" :model="form" class="profile-form">
        <a-form-item label="账号"><a-input v-model:value="form.username" disabled /></a-form-item>
        <a-form-item label="昵称"><a-input v-model:value="form.nickname" /></a-form-item>
        <a-form-item label="头像"><a-input v-model:value="form.avatar" /></a-form-item>
        <a-form-item label="联系方式"><a-input v-model:value="form.phone" /></a-form-item>
        <a-form-item label="个人简介"><a-textarea v-model:value="form.bio" :rows="4" /></a-form-item>
        <a-button type="primary" @click="save">保存资料</a-button>
      </a-form>
    </a-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue';
import { message } from 'ant-design-vue';
import request from '../api/request';

const user = JSON.parse(localStorage.getItem('user') || '{}');
const form = reactive({ ...user });

async function save() {
  const saved = await request.put(`/users/${form.id}/profile`, form);
  localStorage.setItem('user', JSON.stringify(saved));
  message.success('保存成功');
}
</script>

<style scoped>
.profile-form {
  max-width: 640px;
}
</style>
