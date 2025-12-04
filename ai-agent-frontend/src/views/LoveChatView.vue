<template>
  <div class="chat-page love">
    <header class="chat-header">
      <div>
        <p class="eyebrow">AI 恋爱大师</p>
        <h1>像朋友一样与智能恋爱导师畅聊</h1>
        <p class="subline">当前会话 ID：<span>{{ chatId }}</span></p>
      </div>
      <button type="button" class="ghost" :disabled="isStreaming" @click="resetChat">
        重新开启会话
      </button>
    </header>

    <section class="chat-body">
      <div class="messages" ref="messageListRef">
        <p v-if="!messages.length" class="empty-state">
          请输入困惑或场景，例如：“和喜欢的人聊到兴趣怎么接话？”
        </p>
        <div
          v-for="message in messages"
          :key="message.id"
          class="message-row"
          :class="message.role"
        >
          <div class="bubble">
            <p>{{ message.content }}</p>
          </div>
        </div>
      </div>

      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>

      <form class="composer" @submit.prevent="sendMessage">
        <textarea
          v-model="inputMessage"
          placeholder="输入你的问题或场景描述，Shift+Enter 换行"
          :disabled="isStreaming"
          @keydown.enter.exact.prevent="sendMessage"
        ></textarea>
        <button type="submit" :disabled="!canSend">{{ isStreaming ? 'AI 思考中…' : '发送' }}</button>
      </form>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useSseChat } from '../composables/useSseChat'

const { chatId, messages, inputMessage, isStreaming, errorMessage, messageListRef, sendMessage, resetChat } =
  useSseChat({ endpoint: '/ai/love_app/chat/sse', requireChatId: true })

const canSend = computed(() => inputMessage.value.trim().length > 0 && !isStreaming.value)
</script>

<style scoped>
.chat-page {
  min-height: 100vh;
  padding: 32px;
  background: radial-gradient(circle at top, #fff5f8, #fdf2ff 60%, #fff);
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
  color: #f06292;
  text-transform: uppercase;
}

.chat-header h1 {
  margin: 12px 0 4px;
  font-size: clamp(28px, 4vw, 40px);
  color: #311b46;
}

.subline {
  margin: 0;
  color: #6b7280;
}

.subline span {
  font-weight: 600;
  color: #d61f69;
}

.ghost {
  padding: 10px 18px;
  border-radius: 999px;
  border: 1px solid rgba(214, 31, 105, 0.3);
  background: transparent;
  color: #d61f69;
  cursor: pointer;
  transition: all 0.2s ease;
}

.ghost:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.ghost:not(:disabled):hover {
  background: rgba(214, 31, 105, 0.06);
}

.chat-body {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #fff;
  border-radius: 28px;
  padding: 24px;
  box-shadow: 0 25px 50px rgba(244, 114, 182, 0.15);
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
  color: #9ca3af;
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
  color: #1f2937;
  background: rgba(236, 72, 153, 0.1);
}

.message-row.user .bubble {
  background: #ec407a;
  color: #fff;
  border-bottom-right-radius: 6px;
}

.message-row.assistant .bubble {
  background: rgba(236, 72, 153, 0.08);
  border-bottom-left-radius: 6px;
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
  border: 1px solid rgba(236, 72, 153, 0.3);
  resize: none;
  font-size: 15px;
  font-family: inherit;
  outline: none;
}

textarea:focus {
  border-color: #ec407a;
  box-shadow: 0 0 0 2px rgba(236, 72, 153, 0.15);
}

button[type='submit'] {
  padding: 14px 28px;
  border-radius: 20px;
  border: none;
  background: linear-gradient(135deg, #ff7a9e, #ec4899);
  color: #fff;
  font-weight: 600;
  cursor: pointer;
  box-shadow: 0 18px 25px rgba(236, 72, 153, 0.3);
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
