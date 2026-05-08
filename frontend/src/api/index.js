import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 30000,
  headers: { 'Content-Type': 'application/json' }
})

/** 韵脚查找 */
export function findRhymes(text, type = 'all') {
  return api.post('/rhyme/find', { text, type }).then(res => res.data)
}

/** 获取搜索历史 */
export function getHistory() {
  return api.get('/rhyme/history').then(res => res.data)
}

/** 添加收藏 */
export function addFavorite(content, contentType, sourceText) {
  return api.post('/rhyme/favorite', { content, contentType, sourceText }).then(res => res.data)
}

/** 获取收藏列表 */
export function getFavorites() {
  return api.get('/rhyme/favorite').then(res => res.data)
}

/** 取消收藏 */
export function deleteFavorite(id) {
  return api.delete(`/rhyme/favorite/${id}`).then(res => res.data)
}
