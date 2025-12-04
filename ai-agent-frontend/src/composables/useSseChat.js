import { ref, watch, nextTick, onBeforeUnmount } from 'vue'

const API_BASE = import.meta.env.VITE_API_BASE ?? '/api'

const generateId = () => {
  if (typeof crypto !== 'undefined' && crypto.randomUUID) {
    return crypto.randomUUID()
  }
  return `${Date.now()}-${Math.random().toString(16).slice(2)}`
}

export function useSseChat({ endpoint, requireChatId = false, handleAssistantChunk } = {}) {
  if (!endpoint) {
    throw new Error('useSseChat 需要提供 endpoint 参数')
  }

  const chatId = ref(generateId())
  const messages = ref([])
  const inputMessage = ref('')
  const isStreaming = ref(false)
  const errorMessage = ref('')
  const messageListRef = ref(null)

  let eventSource

  const scrollToBottom = () => {
    nextTick(() => {
      if (messageListRef.value) {
        messageListRef.value.scrollTop = messageListRef.value.scrollHeight
      }
    })
  }

  watch(
    messages,
    () => {
      scrollToBottom()
    },
    { deep: true }
  )

  const closeStream = () => {
    if (eventSource) {
      eventSource.close()
      eventSource = null
    }
    isStreaming.value = false
  }

  const pushAssistantMessage = (content = '') => {
    const message = {
      id: generateId(),
      role: 'assistant',
      content
    }
    messages.value.push(message)
    return message
  }

  const resetChat = () => {
    closeStream()
    messages.value = []
    chatId.value = generateId()
    errorMessage.value = ''
  }

  const sendMessage = () => {
    const trimmed = inputMessage.value.trim()
    if (!trimmed || isStreaming.value) return

    messages.value.push({
      id: generateId(),
      role: 'user',
      content: trimmed
    })
    inputMessage.value = ''
    errorMessage.value = ''
    startStream(trimmed)
  }

  const startStream = (content) => {
    closeStream()
    isStreaming.value = true

    const params = new URLSearchParams({ message: content })
    if (requireChatId) {
      params.append('chatId', chatId.value)
    }
    const url = `${API_BASE}${endpoint}?${params.toString()}`

    let assistantMessage = handleAssistantChunk ? null : pushAssistantMessage()

    eventSource = new EventSource(url)

    eventSource.onmessage = (event) => {
      if (event.data === '[DONE]') {
        closeStream()
        return
      }
      if (handleAssistantChunk) {
        handleAssistantChunk({
          text: event.data,
          pushMessage: (text) => pushAssistantMessage(text),
          appendChunk: (chunk) => {
            if (!assistantMessage) {
              assistantMessage = pushAssistantMessage()
            }
            assistantMessage.content += chunk
          }
        })
      } else {
        assistantMessage.content += event.data
      }
    }

    eventSource.onerror = () => {
      if (eventSource && eventSource.readyState === EventSource.CLOSED) {
        closeStream()
        return
      }
      errorMessage.value = '实时连接出错，请稍后重试。'
      closeStream()
    }
  }

  onBeforeUnmount(() => {
    closeStream()
  })

  return {
    chatId,
    messages,
    inputMessage,
    isStreaming,
    errorMessage,
    messageListRef,
    sendMessage,
    resetChat
  }
}
