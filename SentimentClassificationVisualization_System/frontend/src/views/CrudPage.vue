<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">{{ title }}</h2>
      <a-button type="primary" @click="openCreate"><PlusOutlined />新增</a-button>
    </div>
    <div class="toolbar">
      <a-input-search v-model:value="keyword" placeholder="输入关键词筛选" allow-clear />
      <a-button @click="load">刷新</a-button>
    </div>
    <a-table row-key="id" :columns="columns" :data-source="filteredRows" :pagination="{ pageSize: 8 }" bordered>
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button size="small" @click="openEdit(record)">编辑</a-button>
            <a-popconfirm title="确认删除该记录？" @confirm="remove(record.id)">
              <a-button size="small" danger>删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
        <template v-else>
          {{ formatValue(record[column.dataIndex], column.dataIndex) }}
        </template>
      </template>
    </a-table>
    <a-modal v-model:open="modalOpen" :title="editing?.id ? '编辑记录' : '新增记录'" @ok="save">
      <a-form layout="vertical">
        <a-form-item v-for="field in fields" :key="field" :label="fieldLabel(field)">
          <a-textarea v-if="textareaFields.includes(field)" v-model:value="form[field]" :rows="3" />
          <a-switch v-else-if="booleanFields.includes(field)" v-model:checked="form[field]" />
          <a-select v-else-if="enumFields[field]" v-model:value="form[field]">
            <a-select-option v-for="option in enumFields[field]" :key="option.value" :value="option.value">
              {{ option.label }}
            </a-select-option>
          </a-select>
          <a-input v-else v-model:value="form[field]" />
        </a-form-item>
      </a-form>
    </a-modal>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { useRoute } from 'vue-router';
import { message } from 'ant-design-vue';
import { PlusOutlined } from '@ant-design/icons-vue';
import { crudApi } from '../api/modules';

const route = useRoute();
const rows = ref([]);
const keyword = ref('');
const modalOpen = ref(false);
const editing = ref(null);
const form = reactive({});
const title = computed(() => route.meta.title);
const api = computed(() => crudApi(route.meta.base));
const hiddenFields = ['password', 'roles', 'permissions'];
const textareaFields = ['content', 'bio', 'suggestion', 'relatedText', 'description', 'remark'];
const booleanFields = ['enabled'];
const enumFields = {
  cleanStatus: [
    { label: '未清洗', value: 'RAW' },
    { label: '已清洗', value: 'CLEANED' }
  ],
  status: [
    { label: '待处理', value: 'PENDING' },
    { label: '草稿', value: 'DRAFT' },
    { label: '已发布', value: 'PUBLISHED' },
    { label: '启用', value: 'ACTIVE' },
    { label: '停用', value: 'INACTIVE' }
  ],
  level: [
    { label: '高', value: 'HIGH' },
    { label: '中', value: 'MEDIUM' },
    { label: '低', value: 'LOW' }
  ],
  sentiment: [
    { label: '正面', value: 'POSITIVE' },
    { label: '中性', value: 'NEUTRAL' },
    { label: '负面', value: 'NEGATIVE' }
  ]
};

const fieldLabels = {
  content: '内容',
  keyword: '关键词',
  keywords: '关键词',
  sourcePlatform: '来源平台',
  dataType: '数据类型',
  cleanStatus: '清洗状态',
  platform: '平台',
  type: '类型',
  url: '链接地址',
  remark: '备注',
  name: '名称',
  negativeRatioThreshold: '负面占比阈值',
  growthThreshold: '增长阈值',
  enabled: '是否启用',
  warningType: '预警类型',
  level: '预警等级',
  relatedText: '关联文本',
  status: '状态',
  title: '标题',
  category: '分类',
  sentiment: '情感',
  suggestion: '建议',
  username: '账号',
  nickname: '昵称',
  avatar: '头像',
  phone: '手机号',
  bio: '简介',
  code: '编码',
  module: '模块',
  createdAt: '创建时间',
  publishedAt: '发布时间',
  analyzedAt: '分析时间'
};

const fields = computed(() => {
  const sample = editing.value || rows.value[0] || defaultFields(route.meta.base);
  return Object.keys(sample).filter((key) => key !== 'id' && !hiddenFields.includes(key));
});

const columns = computed(() => [
  ...fields.value.slice(0, 6).map((field) => ({
    title: fieldLabel(field),
    dataIndex: field,
    ellipsis: true
  })),
  { title: '操作', key: 'action', width: 150 }
]);

const filteredRows = computed(() => {
  if (!keyword.value) return rows.value;
  return rows.value.filter((row) => JSON.stringify(row).includes(keyword.value));
});

function defaultFields(base) {
  const map = {
    '/opinion-data': { content: '', keyword: '', sourcePlatform: '', dataType: '', cleanStatus: 'RAW' },
    '/data-sources': { platform: '', type: '', url: '', remark: '' },
    '/warning-rules': { name: '', keywords: '', negativeRatioThreshold: 0.4, growthThreshold: 30, enabled: true },
    '/warning-info': { warningType: '', level: 'HIGH', relatedText: '', status: 'PENDING' },
    '/opinion-reports': { title: '', content: '', category: '', sentiment: '', suggestion: '', status: 'DRAFT' },
    '/users': { username: '', nickname: '', avatar: '', phone: '', bio: '', status: 'ACTIVE' },
    '/roles': { code: '', name: '', description: '' },
    '/permissions': { code: '', name: '', module: '' }
  };
  return map[base] || {};
}

function fieldLabel(field) {
  return fieldLabels[field] || field;
}

function formatValue(value, field) {
  if (field === 'status' || field === 'cleanStatus' || field === 'sentiment' || field === 'level') {
    return statusText(value);
  }
  if (field === 'enabled') {
    return value ? '是' : '否';
  }
  return value ?? '';
}

function statusText(value) {
  const map = {
    ACTIVE: '启用',
    INACTIVE: '停用',
    PENDING: '待处理',
    DRAFT: '草稿',
    PUBLISHED: '已发布',
    RAW: '未清洗',
    CLEANED: '已清洗',
    HIGH: '高',
    MEDIUM: '中',
    LOW: '低',
    POSITIVE: '正面',
    NEUTRAL: '中性',
    NEGATIVE: '负面'
  };
  return map[value] || value || '';
}

async function load() {
  rows.value = await api.value.list();
}

function resetForm(record = defaultFields(route.meta.base)) {
  Object.keys(form).forEach((key) => delete form[key]);
  Object.assign(form, record);
}

function openCreate() {
  editing.value = null;
  resetForm();
  modalOpen.value = true;
}

function openEdit(record) {
  editing.value = record;
  resetForm(record);
  modalOpen.value = true;
}

async function save() {
  if (editing.value?.id) await api.value.update(editing.value.id, form);
  else await api.value.create(form);
  modalOpen.value = false;
  message.success('保存成功');
  load();
}

async function remove(id) {
  await api.value.remove(id);
  message.success('删除成功');
  load();
}

watch(() => route.fullPath, load);
onMounted(load);
</script>
