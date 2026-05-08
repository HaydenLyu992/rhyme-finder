<template>
  <div class="pinyin-panel" v-if="analysis && analysis.length">
    <h3>输入文字拼音分解</h3>
    <div class="pinyin-grid">
      <div v-for="(item, idx) in analysis" :key="idx" class="pinyin-item">
        <span class="pinyin-char">{{ item.chineseChar }}</span>
        <div class="pinyin-list">
          <span v-for="(py, pi) in item.pinyinList" :key="pi" class="pinyin-tag">
            {{ py.pinyin }}
          </span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  props: { analysis: { type: Array, default: null } }
}
</script>
