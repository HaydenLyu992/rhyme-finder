<template>
  <div class="app">
    <header class="app-header">
      <h1>中文说唱韵脚检索工具</h1>
      <p class="subtitle">输入中文单字/词组/短句，查找单押与双押韵脚</p>
    </header>

    <div class="main-layout">
      <aside class="sidebar">
        <div class="sidebar-section">
          <h3>搜索历史</h3>
          <div v-if="historyList.length === 0" class="empty-text">暂无历史</div>
          <div v-for="h in historyList" :key="h.id" class="history-item" @click="searchFromHistory(h.searchText)">
            {{ h.searchText }}
          </div>
        </div>
        <div class="sidebar-section">
          <h3>我的收藏</h3>
          <div v-if="favoriteList.length === 0" class="empty-text">暂无收藏</div>
          <div v-for="f in favoriteList" :key="f.id" class="fav-item">
            <span>{{ f.content }}</span>
            <button class="copy-btn" @click="copyText(f.content)" title="复制">📋</button>
            <button class="del-btn" @click="removeFavorite(f.id)">×</button>
          </div>
        </div>
      </aside>

      <main class="content">
        <SearchBar @search="handleSearch" />

        <div v-if="loading" class="loading">
          <div class="spinner"></div>
          <span>查找中...</span>
        </div>
        <div v-else-if="error" class="error-msg">{{ error }}</div>

        <template v-if="result">
          <PinyinPanel :analysis="result.data.inputAnalysis" />
          <div class="results">
            <SingleRhymeCard v-if="showSingle" :group="result.data.singleRhyme" />
            <DoubleRhymeCard v-if="showDouble" :group="result.data.doubleRhyme" />
          </div>
        </template>

        <div v-if="!result && !loading && !error" class="empty-hint">
          <p>输入中文文字，点击"查找韵脚"开始</p>
          <p class="example">试试输入：<strong>希望 / 自由 / 勇敢</strong></p>
        </div>
      </main>
    </div>

    <div v-if="copyToast" class="toast">已复制到剪贴板</div>
  </div>
</template>

<script>
import SearchBar from './components/SearchBar.vue'
import PinyinPanel from './components/PinyinPanel.vue'
import SingleRhymeCard from './components/SingleRhymeCard.vue'
import DoubleRhymeCard from './components/DoubleRhymeCard.vue'
import { findRhymes, getHistory, getFavorites, deleteFavorite } from './api/index.js'

export default {
  components: { SearchBar, PinyinPanel, SingleRhymeCard, DoubleRhymeCard },
  data() {
    return {
      result: null,
      loading: false,
      error: null,
      searchType: 'all',
      historyList: [],
      favoriteList: [],
      copyToast: false
    }
  },
  computed: {
    showSingle() {
      return this.result && (this.searchType === 'all' || this.searchType === 'single')
    },
    showDouble() {
      return this.result && (this.searchType === 'all' || this.searchType === 'double')
    }
  },
  mounted() {
    this.loadHistory()
    this.loadFavorites()
  },
  methods: {
    async handleSearch({ text, type }) {
      this.searchType = type
      this.loading = true
      this.error = null
      this.result = null
      try {
        const data = await findRhymes(text.trim(), type)
        if (data.code === 200) {
          this.result = data
          this.loadHistory()
        } else {
          this.error = data.message || '查询失败'
        }
      } catch (e) {
        this.error = e.response?.data?.message || '网络请求失败，请确认后端服务已启动'
      } finally {
        this.loading = false
      }
    },
    async loadHistory() {
      try {
        const res = await getHistory()
        if (res.code === 200) this.historyList = res.data
      } catch (e) { /* ignore */ }
    },
    async loadFavorites() {
      try {
        const res = await getFavorites()
        if (res.code === 200) this.favoriteList = res.data
      } catch (e) { /* ignore */ }
    },
    searchFromHistory(text) {
      this.$emit('search-history', text)
      // trigger search via SearchBar is not direct, so dispatch a custom event
      window.dispatchEvent(new CustomEvent('search-from-history', { detail: text }))
    },
    async removeFavorite(id) {
      try {
        await deleteFavorite(id)
        this.loadFavorites()
      } catch (e) { /* ignore */ }
    },
    async copyText(text) {
      try {
        await navigator.clipboard.writeText(text)
        this.copyToast = true
        setTimeout(() => { this.copyToast = false }, 1500)
      } catch (e) {
        // fallback
        const ta = document.createElement('textarea')
        ta.value = text
        document.body.appendChild(ta)
        ta.select()
        document.execCommand('copy')
        document.body.removeChild(ta)
        this.copyToast = true
        setTimeout(() => { this.copyToast = false }, 1500)
      }
    }
  },
  created() {
    window.addEventListener('search-from-history', (e) => {
      // handled by SearchBar listening
    })
  }
}
</script>
