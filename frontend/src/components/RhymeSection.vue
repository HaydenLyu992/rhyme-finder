<template>
  <div class="rhyme-section" v-if="items && items.length">
    <h3>{{ label }}</h3>
    <div class="rhyme-tags">
      <span
        v-for="(item, idx) in items"
        :key="idx"
        class="rhyme-tag"
        @click="copyAndFavorite(item)"
        :title="'点击复制并收藏'"
      >
        {{ item }}
      </span>
    </div>
  </div>
</template>

<script>
import { addFavorite } from '../api/index.js'

export default {
  props: { label: String, items: Array },
  methods: {
    async copyAndFavorite(text) {
      try {
        await navigator.clipboard.writeText(text)
      } catch (e) {
        const ta = document.createElement('textarea')
        ta.value = text
        document.body.appendChild(ta)
        ta.select()
        document.execCommand('copy')
        document.body.removeChild(ta)
      }
      // 自动收藏
      try {
        await addFavorite(text, this.label === '单字' ? 'CHAR' : this.label === '词组' ? 'WORD' : this.label === '短语' ? 'PHRASE' : 'SENTENCE', '')
        window.dispatchEvent(new CustomEvent('favorite-updated'))
      } catch (e) { /* ignore */ }
    }
  }
}
</script>
