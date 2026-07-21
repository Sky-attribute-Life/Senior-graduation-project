import request from './request';

export const authApi = {
  login: (data) => request.post('/auth/login', data),
  register: (data) => request.post('/auth/register', data),
  logout: () => request.post('/auth/logout')
};

export const crudApi = (base) => ({
  list: () => request.get(base),
  create: (data) => request.post(base, data),
  update: (id, data) => request.put(`${base}/${id}`, data),
  remove: (id) => request.delete(`${base}/${id}`)
});

export const sentimentApi = {
  ...crudApi('/sentiments'),
  analyze: (id) => request.post(`/sentiments/analyze/${id}`),
  classify: (content) => request.post('/sentiments/classify', { content })
};

export const visualizationApi = {
  dashboard: () => request.get('/visualization/dashboard'),
  ratio: () => request.get('/visualization/sentiment-ratio')
};
