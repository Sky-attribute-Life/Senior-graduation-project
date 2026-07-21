<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">情感分类分析</h2>
      <a-button type="primary" @click="load">刷新</a-button>
    </div>
    <a-row :gutter="16">
      <a-col :xs="24" :lg="9">
        <a-card title="文本情感识别" :bordered="false">
          <a-textarea v-model:value="content" :rows="8" placeholder="请输入需要识别的舆情文本" />
          <a-button type="primary" class="analyze-button" block @click="classify">立即分析</a-button>
          <a-descriptions v-if="current" size="small" bordered :column="1">
            <a-descriptions-item label="情感">{{ sentimentText(current.sentiment) }}</a-descriptions-item>
            <a-descriptions-item label="得分">{{ current.score }}</a-descriptions-item>
            <a-descriptions-item label="关键词">{{ current.keywords }}</a-descriptions-item>
          </a-descriptions>
        </a-card>
      </a-col>
      <a-col :xs="24" :lg="15">
        <a-card title="分类结果管理" :bordered="false">
          <a-table row-key="id" :columns="columns" :data-source="rows" :pagination="{ pageSize: 8 }" bordered />
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import { sentimentApi } from '../api/modules';

const content = ref('产品服务体验很好，公众反馈积极，整体满意度提升。');
const current = ref(null);
const rows = ref([]);

function sentimentText(value) {
  const map = { POSITIVE: '正面', NEUTRAL: '中性', NEGATIVE: '负面' };
  return map[value] || value || '';
}

const columns = [
  { title: '文本内容', dataIndex: 'content', ellipsis: true },
  { title: '分类类别', dataIndex: 'sentiment', width: 120, customRender: ({ text }) => sentimentText(text) },
  { title: '情感关键词', dataIndex: 'keywords' },
  { title: '分析时间', dataIndex: 'analyzedAt', width: 180 }
];

async function load() {
  rows.value = await sentimentApi.list();
}

async function classify() {
  current.value = await sentimentApi.classify(content.value);
}

onMounted(load);
</script>

<style scoped>
.analyze-button {
  margin: 12px 0;
}
</style>
