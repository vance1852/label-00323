<template>
  <div>
    <!-- Compact Hero -->
    <section class="py-10 bg-gradient-to-br from-cyan-50 via-white to-blue-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6 text-center">
        <h1 class="text-3xl font-bold text-gray-900 mb-2">技术文章</h1>
        <p class="text-gray-500">分享技术心得、开发经验和最佳实践</p>
      </div>
    </section>

    <!-- 分类筛选 -->
    <section
      class="py-4 border-b border-gray-100 sticky top-14 bg-white/95 backdrop-blur z-30"
    >
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="flex items-center gap-2 overflow-x-auto pb-1">
          <button
            @click="selectedCategory = null"
            class="px-4 py-2 rounded-full text-sm font-medium whitespace-nowrap transition-all"
            :class="
              selectedCategory === null
                ? 'bg-gradient-to-r from-cyan-500 to-blue-500 text-white shadow-md'
                : 'bg-gray-100 text-gray-600 hover:bg-gray-200'
            "
          >
            全部
          </button>
          <button
            v-for="cat in categories"
            :key="cat.id"
            @click="selectedCategory = cat.id"
            class="px-4 py-2 rounded-full text-sm font-medium whitespace-nowrap transition-all"
            :class="
              selectedCategory === cat.id
                ? 'bg-gradient-to-r from-cyan-500 to-blue-500 text-white shadow-md'
                : 'bg-gray-100 text-gray-600 hover:bg-gray-200'
            "
          >
            {{ cat.name }}
          </button>
        </div>
      </div>
    </section>

    <!-- 文章列表 -->
    <section class="py-10">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div
          class="flex items-center justify-between mb-6 text-sm text-gray-500"
        >
          <span
            >共
            <span class="font-semibold text-cyan-500">{{
              filteredArticles.length
            }}</span>
            篇文章</span
          >
        </div>

        <div class="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          <NuxtLink
            v-for="(article, index) in filteredArticles"
            :key="article.id"
            :to="`/articles/${article.id}`"
            class="card-hover overflow-hidden group animate-fade-up"
            :style="{ animationDelay: `${index * 0.05}s` }"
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
              <h2
                class="font-bold text-gray-900 mb-2 line-clamp-2 group-hover:text-cyan-500 transition-colors"
              >
                {{ article.title }}
              </h2>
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

        <div v-if="!filteredArticles.length" class="text-center py-16">
          <div
            class="w-16 h-16 mx-auto mb-4 rounded-full bg-gray-100 flex items-center justify-center"
          >
            <svg
              class="w-8 h-8 text-gray-300"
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
          <p class="text-gray-400">暂无文章</p>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
const api = useApi();
const selectedCategory = ref<number | null>(null);

const { data: articlesData } = await useAsyncData("articles", () =>
  api.get<any>("/api/articles", { status: 1, size: 100 }),
);
const { data: categories } = await useAsyncData("categories", () =>
  api.get<any[]>("/api/categories"),
);

const articles = computed(() => articlesData.value?.records || []);

const filteredArticles = computed(() => {
  if (!selectedCategory.value) return articles.value;
  return articles.value.filter(
    (a: any) => a.categoryId === selectedCategory.value,
  );
});

const totalViews = computed(() =>
  articles.value.reduce((sum: number, a: any) => sum + (a.viewCount || 0), 0),
);

const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    year: "numeric",
    month: "short",
    day: "numeric",
  });
};

useHead({ title: "技术文章 - 个人官网" });
</script>
