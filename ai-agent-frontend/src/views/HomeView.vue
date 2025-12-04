<template>
  <div class="home-page">
    <header class="hero">
      <div>
        <p class="eyebrow">AI 多应用体验站</p>
        <h1>选择一个应用，开启与你的专属 AI 对话</h1>
        <p class="subtitle">
          针对不同场景打造的实时流式聊天体验，支持多路 SSE 推理，带来沉浸式互动效果。
        </p>
      </div>
    </header>

    <section class="app-grid">
      <article v-for="app in apps" :key="app.route" class="app-card" :style="{ '--accent': app.accent }">
        <div class="card-header">
          <span class="badge">{{ app.badge }}</span>
          <h2>{{ app.title }}</h2>
          <p>{{ app.description }}</p>
        </div>

        <ul class="highlights">
          <li v-for="item in app.highlights" :key="item">{{ item }}</li>
        </ul>

        <router-link class="enter-button" :to="app.route">进入应用</router-link>
      </article>
    </section>
  </div>
</template>

<script setup>
const apps = [
  {
    title: 'AI 恋爱大师',
    description: '模拟恋爱话术与情感建议，为你排忧解惑。'
      + '进入后自动生成聊天室 ID，便于区分不同会话。',
    route: '/love-chat',
    badge: '情感陪伴 · SSE',
    accent: '#ff7a9e',
    highlights: ['双向话术示例', '实时流式输出', '会话上下文隔离']
  },
  {
    title: 'AI 超级智能体',
    description: '多工具融合的智能体，处理更复杂的分析与执行任务。',
    route: '/manus-chat',
    badge: '多工具 · SSE',
    accent: '#6c83ff',
    highlights: ['调度多工具', '长文本处理', '结构化响应']
  }
]
</script>

<style scoped>
.home-page {
  min-height: 100vh;
  background: radial-gradient(circle at top, #fdf3ff, #f7f9ff 45%, #f2f4ff);
  padding: 48px 32px 64px;
  box-sizing: border-box;
}

.hero {
  max-width: 960px;
  margin: 0 auto 48px;
  text-align: left;
}

.eyebrow {
  margin: 0;
  font-size: 14px;
  font-weight: 600;
  letter-spacing: 0.2em;
  color: #7f56d9;
  text-transform: uppercase;
}

.hero h1 {
  margin: 12px 0;
  font-size: clamp(32px, 4vw, 48px);
  color: #111827;
}

.subtitle {
  margin: 0;
  font-size: 18px;
  color: #4b5563;
  line-height: 1.6;
}

.app-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(320px, 1fr));
  gap: 24px;
  max-width: 1200px;
  margin: 0 auto;
}

.app-card {
  background: #fff;
  border-radius: 24px;
  padding: 32px;
  box-shadow: 0 20px 45px rgba(15, 23, 42, 0.08);
  display: flex;
  flex-direction: column;
  gap: 24px;
  border: 1px solid rgba(15, 23, 42, 0.06);
}

.card-header h2 {
  margin: 12px 0 8px;
  font-size: 24px;
  color: #111827;
}

.card-header p {
  margin: 0;
  line-height: 1.6;
  color: #4b5563;
  min-height: 66px;
}

.badge {
  display: inline-flex;
  align-items: center;
  padding: 6px 14px;
  border-radius: 999px;
  background: color-mix(in srgb, var(--accent) 15%, white);
  color: var(--accent);
  font-size: 13px;
  font-weight: 600;
}

.highlights {
  list-style: none;
  padding: 0;
  margin: 0;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.highlights li {
  padding: 6px 12px;
  border-radius: 12px;
  background: rgba(15, 23, 42, 0.05);
  font-size: 14px;
  color: #374151;
}

.enter-button {
  margin-top: auto;
  display: inline-flex;
  justify-content: center;
  align-items: center;
  padding: 12px 18px;
  border-radius: 14px;
  background: var(--accent);
  color: #fff;
  font-weight: 600;
  text-decoration: none;
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  box-shadow: 0 15px 25px rgba(0, 0, 0, 0.12);
}

.enter-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 20px 30px rgba(0, 0, 0, 0.18);
}

@media (max-width: 600px) {
  .home-page {
    padding: 32px 20px 48px;
  }

  .app-card {
    padding: 24px;
  }
}
</style>
