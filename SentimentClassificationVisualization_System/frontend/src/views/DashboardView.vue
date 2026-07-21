<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">数据看板</h2>
      <a-button type="primary" @click="load">刷新</a-button>
    </div>
    <div class="metric-grid">
      <a-card v-for="item in metrics" :key="item.label" :bordered="false">
        <a-statistic :title="item.label" :value="item.value" />
      </a-card>
    </div>
    <a-row :gutter="16">
      <a-col :xs="24" :lg="14">
        <a-card title="舆情趋势分析" :bordered="false">
          <div ref="trendEl" class="chart"></div>
        </a-card>
      </a-col>
      <a-col :xs="24" :lg="10">
        <a-card title="情感占比统计" :bordered="false">
          <div ref="ratioEl" class="chart"></div>
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>

<script setup>
import { computed, nextTick, onMounted, ref } from 'vue';
import * as echarts from 'echarts';
import { visualizationApi } from '../api/modules';

const data = ref({ totalOpinion: 0, sentimentRatio: {}, trend: [] });
const trendEl = ref();
const ratioEl = ref();

const metrics = computed(() => [
  { label: '舆情文本总量', value: data.value.totalOpinion || 0 },
  { label: '正面数量', value: data.value.sentimentRatio?.POSITIVE || 0 },
  { label: '中性数量', value: data.value.sentimentRatio?.NEUTRAL || 0 },
  { label: '负面数量', value: data.value.sentimentRatio?.NEGATIVE || 0 }
]);

function sentimentText(value) {
  const map = { POSITIVE: '正面', NEUTRAL: '中性', NEGATIVE: '负面' };
  return map[value] || value;
}

async function load() {
  data.value = await visualizationApi.dashboard();
  await nextTick();
  renderCharts();
}

function renderCharts() {
  echarts.init(trendEl.value).setOption({
    tooltip: {},
    xAxis: { type: 'category', data: data.value.trend.map((item) => item.date) },
    yAxis: { type: 'value' },
    series: [{ type: 'line', smooth: true, data: data.value.trend.map((item) => item.count), areaStyle: {} }]
  });

  const ratio = data.value.sentimentRatio || {};
  echarts.init(ratioEl.value).setOption({
    tooltip: { trigger: 'item' },
    legend: { orient: 'vertical', left: 'left' },
    series: [{
      type: 'pie',
      radius: ['45%', '70%'],
      data: Object.keys(ratio).map((name) => ({ name: sentimentText(name), value: ratio[name] }))
    }]
  });
}

onMounted(load);
</script>

<style scoped>
.chart {
  height: 320px;
}
</style>
