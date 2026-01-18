<template>
  <div>
    <!-- Compact Hero Section -->
    <section class="py-16 bg-gradient-to-br from-cyan-50 via-white to-blue-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="grid lg:grid-cols-5 gap-10 items-center">
          <!-- Left content -->
          <div class="lg:col-span-3 animate-fade-up">
            <div
              class="inline-flex items-center gap-2 px-3 py-1.5 rounded-full bg-white border border-cyan-100 shadow-sm mb-5"
            >
              <span
                class="w-2 h-2 rounded-full bg-green-500 animate-pulse"
              ></span>
              <span class="text-sm text-gray-600">开放合作中</span>
            </div>

            <h1 class="text-3xl sm:text-4xl font-bold text-gray-900 mb-4">
              你好，我是
              <span class="text-gradient">{{
                profile?.nickname || "开发者"
              }}</span>
            </h1>

            <p class="text-gray-600 mb-6 leading-relaxed max-w-xl">
              {{
                profile?.bio ||
                "全栈开发工程师，热衷于构建优雅、高效的 Web 应用程序。"
              }}
            </p>

            <div class="flex flex-wrap gap-3 mb-6">
              <NuxtLink to="/articles" class="btn btn-primary">
                <svg
                  class="w-4 h-4"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"
                  />
                </svg>
                阅读文章
              </NuxtLink>
              <NuxtLink to="/about" class="btn btn-outline">了解更多</NuxtLink>
            </div>

            <div class="flex items-center gap-3">
              <span class="text-sm text-gray-400">关注我：</span>
              <a
                v-if="profile?.github"
                :href="profile.github"
                target="_blank"
                class="w-9 h-9 rounded-lg bg-white border border-gray-200 flex items-center justify-center text-gray-500 hover:text-cyan-500 hover:border-cyan-300 transition-all"
              >
                <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 24 24">
                  <path
                    d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"
                  />
                </svg>
              </a>
              <button
                v-if="profile?.email"
                @click="copyEmail"
                class="w-9 h-9 rounded-lg bg-white border border-gray-200 flex items-center justify-center text-gray-500 hover:text-cyan-500 hover:border-cyan-300 transition-all cursor-pointer"
              >
                <svg
                  class="w-5 h-5 pointer-events-none"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"
                  />
                </svg>
              </button>
            </div>
          </div>

          <!-- Right - Stats -->
          <div class="lg:col-span-2 animate-fade-up delay-100">
            <div class="grid grid-cols-2 gap-3">
              <div class="glass-card p-4 text-center">
                <div class="stat-number">{{ totalArticles }}</div>
                <div class="text-sm text-gray-500">技术文章</div>
              </div>
              <div class="glass-card p-4 text-center">
                <div class="stat-number">{{ totalViews.toLocaleString() }}</div>
                <div class="text-sm text-gray-500">总阅读量</div>
              </div>
              <div class="glass-card p-4 text-center">
                <div class="stat-number">{{ skills?.length || 0 }}</div>
                <div class="text-sm text-gray-500">技术栈</div>
              </div>
              <div class="glass-card p-4 text-center">
                <div class="stat-number">8+</div>
                <div class="text-sm text-gray-500">年经验</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 最新文章 -->
    <section class="py-14">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="flex items-center justify-between mb-8">
          <div>
            <h2 class="text-2xl font-bold text-gray-900">最新文章</h2>
            <p class="text-gray-500 text-sm mt-1">技术分享与经验总结</p>
          </div>
          <NuxtLink
            to="/articles"
            class="text-sm font-medium text-cyan-500 hover:text-cyan-600 flex items-center gap-1"
          >
            查看全部
            <svg
              class="w-4 h-4"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M9 5l7 7-7 7"
              />
            </svg>
          </NuxtLink>
        </div>

        <div class="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          <NuxtLink
            v-for="(article, index) in articles"
            :key="article.id"
            :to="`/articles/${article.id}`"
            class="card-hover overflow-hidden group animate-fade-up"
            :style="{ animationDelay: `${index * 0.1}s` }"
          >
            <!-- 封面图片 -->
            <div class="aspect-[2/1] overflow-hidden bg-gray-100">
              <img
                v-if="article.coverImage"
                :src="article.coverImage"
                :alt="article.title"
                class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
              />
              <div
                v-else
                class="w-full h-full bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center"
              >
                <svg
                  class="w-12 h-12 text-white/50"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z"
                  />
                </svg>
              </div>
            </div>
            <div class="p-5">
              <div class="flex items-center gap-2 mb-2">
                <span class="tag">{{ article.categoryName || "未分类" }}</span>
                <span class="text-xs text-gray-400">{{
                  formatDate(article.publishedAt)
                }}</span>
              </div>
              <h3
                class="font-bold text-gray-900 mb-2 line-clamp-2 group-hover:text-cyan-500 transition-colors"
              >
                {{ article.title }}
              </h3>
              <p class="text-sm text-gray-500 line-clamp-2">
                {{ article.summary }}
              </p>
              <div
                class="flex items-center justify-between mt-4 pt-4 border-t border-gray-50"
              >
                <span class="text-xs text-gray-400 flex items-center gap-1">
                  <svg
                    class="w-4 h-4"
                    fill="none"
                    stroke="currentColor"
                    viewBox="0 0 24 24"
                  >
                    <path
                      stroke-linecap="round"
                      stroke-linejoin="round"
                      stroke-width="2"
                      d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"
                    />
                    <path
                      stroke-linecap="round"
                      stroke-linejoin="round"
                      stroke-width="2"
                      d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"
                    />
                  </svg>
                  {{ article.viewCount }}
                </span>
                <span class="text-cyan-500 text-sm font-medium">阅读 →</span>
              </div>
            </div>
          </NuxtLink>
        </div>
      </div>
    </section>

    <!-- 技能展示 -->
    <section class="py-14 bg-gray-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="text-center mb-10">
          <h2 class="text-2xl font-bold text-gray-900 mb-2">技术栈</h2>
          <p class="text-gray-500 text-sm">我擅长的技术和工具</p>
        </div>

        <div class="grid grid-cols-2 sm:grid-cols-4 lg:grid-cols-8 gap-4">
          <div
            v-for="skill in skills?.slice(0, 8)"
            :key="skill.id"
            class="card p-4 text-center hover:shadow-lg hover:-translate-y-1 transition-all"
          >
            <Icon
              :name="skill.icon || 'ph:code'"
              class="text-2xl text-cyan-500 mb-2"
            />
            <div class="text-sm font-medium text-gray-700">
              {{ skill.name }}
            </div>
          </div>
        </div>

        <div class="text-center mt-8">
          <NuxtLink
            to="/about"
            class="text-sm text-cyan-500 hover:text-cyan-600"
          >
            查看全部技能 →
          </NuxtLink>
        </div>
      </div>
    </section>

    <!-- 工作经历 -->
    <section class="py-14">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="text-center mb-10">
          <h2 class="text-2xl font-bold text-gray-900 mb-2">工作经历</h2>
          <p class="text-gray-500 text-sm">持续成长，不断突破</p>
        </div>

        <div class="grid md:grid-cols-2 gap-4">
          <div
            v-for="exp in experiences"
            :key="exp.id"
            class="card p-5 hover:shadow-lg transition-shadow"
          >
            <div class="flex items-start gap-4">
              <div
                class="w-10 h-10 rounded-xl bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center text-white flex-shrink-0"
              >
                <svg
                  class="w-5 h-5"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M21 13.255A23.931 23.931 0 0112 15c-3.183 0-6.22-.62-9-1.745M16 6V4a2 2 0 00-2-2h-4a2 2 0 00-2 2v2m4 6h.01M5 20h14a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"
                  />
                </svg>
              </div>
              <div class="flex-1 min-w-0">
                <h3 class="font-bold text-gray-900">{{ exp.position }}</h3>
                <p class="text-cyan-500 text-sm">{{ exp.company }}</p>
                <p class="text-xs text-gray-400 mt-1">
                  {{ formatExpDate(exp.startDate) }} -
                  {{ exp.endDate ? formatExpDate(exp.endDate) : "至今" }}
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA -->
    <section class="py-14 bg-gradient-to-r from-cyan-500 to-blue-600">
      <div class="max-w-4xl mx-auto px-4 sm:px-6 text-center">
        <h2 class="text-2xl font-bold text-white mb-3">
          有项目想法？让我们聊聊
        </h2>
        <p class="text-cyan-100 mb-6">
          无论是技术咨询、项目合作还是职业交流，都欢迎联系
        </p>
        <button
          v-if="profile?.email"
          @click="copyEmail"
          class="inline-flex items-center gap-2 px-6 py-3 bg-white text-cyan-600 rounded-xl font-semibold hover:bg-cyan-50 transition-colors shadow-lg cursor-pointer"
        >
          <svg
            class="w-5 h-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              stroke-linecap="round"
              stroke-linejoin="round"
              stroke-width="2"
              d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"
            />
          </svg>
          发送邮件
        </button>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
const api = useApi();
const toast = useToast();

const { data: profile } = await useAsyncData("profile", () =>
  api.get<any>("/api/profile"),
);
const { data: skills } = await useAsyncData("skills", () =>
  api.get<any[]>("/api/skills"),
);
const { data: experiences } = await useAsyncData("experiences", () =>
  api.get<any[]>("/api/experiences"),
);
const { data: articlesData } = await useAsyncData("latestArticles", () =>
  api.get<any>("/api/articles", { status: 1, size: 6 }),
);

const articles = computed(() => articlesData.value?.records || []);
const totalArticles = computed(() => articlesData.value?.total || 0);
const totalViews = computed(() =>
  articles.value.reduce((sum: number, a: any) => sum + (a.viewCount || 0), 0),
);

const copyEmail = async () => {
  if (profile.value?.email) {
    await navigator.clipboard.writeText(profile.value.email);
    toast.success("邮箱地址已复制");
  }
};

const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    month: "short",
    day: "numeric",
  });
};

const formatExpDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    year: "numeric",
    month: "short",
  });
};

useHead({ title: "首页 - 个人官网" });
</script>
