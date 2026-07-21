import axios from 'axios';

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
});

request.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

request.interceptors.response.use((response) => {
  const body = response.data;
  if (body && body.success === false) {
    return Promise.reject(new Error(body.message || '请求失败'));
  }
  return body?.data ?? body;
});

export default request;
