<template>
  <div class="search-bar">
    <textarea
      v-model="text"
      placeholder="输入中文单字/词组/短句/句子，如：希望、自由翱翔、跟着节奏走..."
      rows="3"
      class="search-input"
      @keydown.enter.exact.prevent="doSearch"
    ></textarea>
    <div class="search-actions">
      <div class="type-selector">
        <label v-for="opt in typeOptions" :key="opt.value" class="type-option">
          <input type="radio" v-model="searchType" :value="opt.value" />
          <span>{{ opt.label }}</span>
        </label>
      </div>
      <button class="search-btn" :disabled="!text.trim()" @click="doSearch">
        查找韵脚
      </button>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      text: '',
      searchType: 'all',
      typeOptions: [
        { label: '全部', value: 'all' },
        { label: '单押', value: 'single' },
        { label: '双押', value: 'double' }
      ]
    }
  },
  methods: {
    doSearch() {
      if (!this.text.trim()) return
      this.$emit('search', { text: this.text, type: this.searchType })
    }
  },
  mounted() {
    window.addEventListener('search-from-history', (e) => {
      this.text = e.detail
      this.doSearch()
    })
  }
}
</script>
