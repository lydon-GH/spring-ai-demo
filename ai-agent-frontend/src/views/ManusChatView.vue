<template>
  <div class="chat-page manus">
    <header class="chat-header">
      <div>
        <p class="eyebrow">AI 超级智能体</p>
        <h1>多工具协同的实时智能助手</h1>
        <p class="subline">更适合长文本推理、复杂任务拆解与结构化输出。</p>
      </div>
      <button type="button" class="ghost" :disabled="isStreaming" @click="resetChat">
        清空上下文
      </button>
    </header>

    <section class="chat-body">
      <div class="messages" ref="messageListRef">
        <p v-if="!messages.length" class="empty-state">
          示例："帮我总结这段市场调研摘要，并生成项目执行清单"
        </p>
        <div v-for="message in messages" :key="message.id" class="message-row" :class="message.role">
          <div class="bubble">
            <p>{{ message.content }}</p>
          </div>
        </div>
      </div>

      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>

      <form class="composer" @submit.prevent="sendMessage">
        <textarea
          v-model="inputMessage"
          placeholder="输入你的需求描述，Shift+Enter 换行"
          :disabled="isStreaming"
          @keydown.enter.exact.prevent="sendMessage"
        ></textarea>
        <button type="submit" :disabled="!canSend">{{ isStreaming ? 'AI 综合分析中…' : '发送' }}</button>
      </form>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useSseChat } from '../composables/useSseChat'

let currentStepMessage = null

const { messages, inputMessage, isStreaming, errorMessage, messageListRef, sendMessage, resetChat } = useSseChat({
  endpoint: '/ai/manus/chat',
  handleAssistantChunk: ({ text, pushMessage }) => {
    if (!text) return
    const normalized = text.replace(/\r\n/g, '\n')
    const segments = normalized.split(/(?=step\s*\d+)/i)
    segments.forEach((segment) => {
      const trimmed = segment.trim()
      if (!trimmed) return
      if (/^step\s*\d+/i.test(trimmed)) {
        currentStepMessage = pushMessage(trimmed)
      } else if (currentStepMessage) {
        currentStepMessage.content += `\n${trimmed}`
      } else {
        currentStepMessage = pushMessage(trimmed)
      }
    })
  }
})

const canSend = computed(() => inputMessage.value.trim().length > 0 && !isStreaming.value)
</script>

<style scoped>
.chat-page {
  min-height: 100vh;
  padding: 32px;
  background: radial-gradient(circle at top, #eef2ff, #e0f2fe 60%, #f8fafc);
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 16px;
}

.eyebrow {
  margin: 0;
  font-size: 14px;
  letter-spacing: 0.2em;
  color: #4c6ef5;
  text-transform: uppercase;
}

.chat-header h1 {
  margin: 12px 0 4px;
  font-size: clamp(28px, 4vw, 40px);
  color: #0f172a;
}

.subline {
  margin: 0;
  color: #475569;
}

.ghost {
  padding: 10px 18px;
  border-radius: 999px;
  border: 1px solid rgba(76, 110, 245, 0.35);
  background: transparent;
  color: #4c6ef5;
  cursor: pointer;
  transition: all 0.2s ease;
}

.ghost:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.ghost:not(:disabled):hover {
  background: rgba(76, 110, 245, 0.08);
}

.chat-body {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #fff;
  border-radius: 28px;
  padding: 24px;
  box-shadow: 0 25px 60px rgba(99, 102, 241, 0.16);
}

.messages {
  flex: 1;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 16px;
  padding: 8px 6px;
}

.empty-state {
  margin: 0;
  text-align: center;
  color: #94a3b8;
}

.message-row {
  display: flex;
}

.message-row.user {
  justify-content: flex-end;
}

.message-row.assistant {
  justify-content: flex-start;
}

.bubble {
  max-width: min(70%, 520px);
  padding: 14px 18px;
  border-radius: 18px;
  line-height: 1.6;
  font-size: 15px;
  color: #0f172a;
  white-space: pre-wrap;
  word-break: break-word;
  overflow-wrap: anywhere;
}

.bubble p {
  margin: 0;
}

.message-row.user .bubble {
  background: linear-gradient(135deg, #6366f1, #3b82f6);
  color: #fff;
  border-bottom-right-radius: 6px;
}

.message-row.assistant .bubble {
  background: rgba(99, 102, 241, 0.12);
  border-bottom-left-radius: 6px;
  color: #1e293b;
}

.error {
  margin: 12px 0 0;
  color: #ef4444;
  font-size: 14px;
}

.composer {
  margin-top: 16px;
  display: flex;
  gap: 12px;
  align-items: flex-end;
}

textarea {
  flex: 1;
  height: 110px;
  padding: 14px;
  border-radius: 18px;
  border: 1px solid rgba(99, 102, 241, 0.35);
  resize: none;
  font-size: 15px;
  font-family: inherit;
  outline: none;
}

textarea:focus {
  border-color: #3b82f6;
  box-shadow: 0 0 0 2px rgba(59, 130, 246, 0.2);
}

button[type='submit'] {
  padding: 14px 28px;
  border-radius: 20px;
  border: none;
  background: linear-gradient(135deg, #6366f1, #3b82f6);
  color: #fff;
  font-weight: 600;
  cursor: pointer;
  box-shadow: 0 18px 25px rgba(79, 70, 229, 0.3);
  transition: transform 0.2s ease;
}

button[type='submit']:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  box-shadow: none;
}

button[type='submit']:not(:disabled):hover {
  transform: translateY(-2px);
}

@media (max-width: 720px) {
  .chat-page {
    padding: 16px;
  }

  .chat-header {
    flex-direction: column;
  }

  .composer {
    flex-direction: column;
  }

  button[type='submit'] {
    width: 100%;
  }
}
</style>
