<template>
  <div>
    <article v-if="article" class="py-8">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <!-- 返回按钮 -->
        <NuxtLink
          to="/articles"
          class="inline-flex items-center gap-1 text-sm text-gray-500 hover:text-cyan-500 mb-6"
        >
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
              d="M15 19l-7-7 7-7"
            />
          </svg>
          返回列表
        </NuxtLink>

        <!-- 文章头部 -->
        <header class="mb-8">
          <div class="flex flex-wrap items-center gap-3 mb-4">
            <span class="tag">{{ article.categoryName || "未分类" }}</span>
            <span class="text-sm text-gray-400">{{
              formatDate(article.publishedAt)
            }}</span>
            <span class="text-sm text-gray-400 flex items-center gap-1">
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
              {{ article.viewCount }} 阅读
            </span>
          </div>
          <h1 class="text-3xl sm:text-4xl font-bold text-gray-900 mb-4">
            {{ article.title }}
          </h1>
          <p
            v-if="article.summary"
            class="text-lg text-gray-500 leading-relaxed"
          >
            {{ article.summary }}
          </p>
        </header>

        <!-- 封面图片 -->
        <div v-if="article.coverImage" class="mb-8 rounded-2xl overflow-hidden">
          <img
            :src="article.coverImage"
            :alt="article.title"
            class="w-full h-auto"
          />
        </div>

        <!-- 文章内容 -->
        <div class="card p-6 sm:p-10">
          <div class="prose max-w-none" v-html="renderedContent"></div>
        </div>

        <!-- 底部操作 -->
        <footer class="mt-8 flex items-center justify-between">
          <NuxtLink to="/articles" class="btn btn-outline">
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
                d="M15 19l-7-7 7-7"
              />
            </svg>
            全部文章
          </NuxtLink>
          <button @click="copyLink" class="btn btn-ghost">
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
                d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"
              />
            </svg>
            复制链接
          </button>
        </footer>
      </div>
    </article>

    <div v-else class="min-h-[50vh] flex items-center justify-center">
      <p class="text-gray-400">加载中...</p>
    </div>

    <!-- Toast -->
    <Transition
      enter-active-class="transition duration-200 ease-out"
      enter-from-class="opacity-0 translate-y-2"
      enter-to-class="opacity-100 translate-y-0"
      leave-active-class="transition duration-150 ease-in"
      leave-from-class="opacity-100 translate-y-0"
      leave-to-class="opacity-0 translate-y-2"
    >
      <div
        v-if="showToast"
        class="fixed bottom-6 left-1/2 -translate-x-1/2 px-4 py-2 bg-gray-900 text-white text-sm rounded-lg shadow-lg"
      >
        {{ toastMessage }}
      </div>
    </Transition>
  </div>
</template>

<script setup lang="ts">
import { marked } from "marked";

const route = useRoute();
const api = useApi();

const showToast = ref(false);
const toastMessage = ref("");

const { data: article } = await useAsyncData(`article-${route.params.id}`, () =>
  api.get<any>(`/api/articles/${route.params.id}`),
);

const renderedContent = computed(() => {
  if (!article.value?.content) return "";
  return marked(article.value.content);
});

const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    year: "numeric",
    month: "long",
    day: "numeric",
  });
};

const copyLink = async () => {
  await navigator.clipboard.writeText(window.location.href);
  toastMessage.value = "链接已复制";
  showToast.value = true;
  setTimeout(() => {
    showToast.value = false;
  }, 2000);
};

useHead({ title: computed(() => article.value?.title || "文章详情") });
</script>
