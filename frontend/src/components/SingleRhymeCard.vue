<template>
  <div class="rhyme-card single" v-if="group">
    <h2>🔥 单押（韵母相同，忽略声调）</h2>
    <RhymeSection label="单字" :items="group.characters" />
    <RhymeSection label="词组" :items="group.words" />
    <RhymeSection label="短语" :items="group.phrases" />
    <RhymeSection label="句子" :items="group.sentences" />
    <div v-if="isEmpty" class="no-result">暂无匹配结果</div>
  </div>
</template>

<script>
import RhymeSection from './RhymeSection.vue'
export default {
  components: { RhymeSection },
  props: { group: Object },
  computed: {
    isEmpty() {
      const g = this.group
      return !g?.characters?.length && !g?.words?.length && !g?.phrases?.length && !g?.sentences?.length
    }
  }
}
</script>
