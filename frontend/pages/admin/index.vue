<template>
  <div>
    <div class="mb-8">
      <h1 class="text-2xl font-bold text-gray-900">概览</h1>
      <p class="text-gray-500 mt-1">
        欢迎回来，{{ authStore.user?.nickname || "管理员" }}
      </p>
    </div>
    <div class="grid grid-cols-2 lg:grid-cols-4 gap-4 mb-8">
      <div class="card p-5 border-2 border-dashed border-gray-200">
        <div class="text-sm text-gray-500 mb-1">文章数量</div>
        <div class="text-2xl font-bold text-primary-600">
          {{ stats.articleCount }}
        </div>
      </div>
      <div class="card p-5 border-2 border-dashed border-gray-200">
        <div class="text-sm text-gray-500 mb-1">总阅读量</div>
        <div class="text-2xl font-bold text-primary-600">
          {{ stats.totalViews }}
        </div>
      </div>
      <div class="card p-5 border-2 border-dashed border-gray-200">
        <div class="text-sm text-gray-500 mb-1">分类数量</div>
        <div class="text-2xl font-bold text-primary-600">
          {{ stats.categoryCount }}
        </div>
      </div>
      <div class="card p-5 border-2 border-dashed border-gray-200">
        <div class="text-sm text-gray-500 mb-1">技能数量</div>
        <div class="text-2xl font-bold text-primary-600">
          {{ stats.skillCount }}
        </div>
      </div>
    </div>
    <div class="card p-5 mb-8">
      <h2 class="font-medium text-gray-900 mb-4">快捷操作</h2>
      <div class="flex flex-wrap gap-3">
        <NuxtLink to="/admin/articles" class="btn btn-primary"
          >新建文章</NuxtLink
        >
        <NuxtLink to="/admin/profile" class="btn btn-secondary"
          >编辑资料</NuxtLink
        >
        <NuxtLink to="/" target="_blank" class="btn btn-outline"
          >查看网站</NuxtLink
        >
      </div>
    </div>
    <div class="card">
      <div
        class="flex items-center justify-between p-5 border-b border-gray-100"
      >
        <h2 class="font-medium text-gray-900">最近文章</h2>
        <NuxtLink
          to="/admin/articles"
          class="text-sm text-gray-500 hover:text-primary-500"
          >查看全部</NuxtLink
        >
      </div>
      <div class="divide-y divide-gray-100">
        <div
          v-for="article in recentArticles"
          :key="article.id"
          class="flex items-center justify-between p-5"
        >
          <div class="min-w-0 flex-1">
            <h3 class="font-medium text-gray-900 truncate">
              {{ article.title }}
            </h3>
            <p class="text-sm text-gray-500 mt-1">
              {{ formatDate(article.createdAt) }}
            </p>
          </div>
          <div class="flex items-center gap-4 ml-4">
            <span class="tag" :class="article.status === 1 ? 'tag-dark' : ''">{{
              article.status === 1 ? "已发布" : "草稿"
            }}</span>
            <span class="text-sm text-gray-400"
              >{{ article.viewCount }} 次阅读</span
            >
          </div>
        </div>
      </div>
      <div
        v-if="!recentArticles?.length"
        class="p-12 text-center text-gray-400"
      >
        暂无文章
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
definePageMeta({ layout: "admin", middleware: "auth" });
const api = useApi();
const authStore = useAuthStore();
const { data: articlesData } = await useAsyncData("adminArticles", () =>
  api.get<any>("/api/articles", { size: 5 }),
);
const { data: categories } = await useAsyncData("adminCategories", () =>
  api.get<any[]>("/api/categories"),
);
const { data: skills } = await useAsyncData("adminSkills", () =>
  api.get<any[]>("/api/skills"),
);
const recentArticles = computed(() => articlesData.value?.records || []);
const stats = computed(() => ({
  articleCount: articlesData.value?.total || 0,
  totalViews: recentArticles.value.reduce(
    (sum: number, a: any) => sum + (a.viewCount || 0),
    0,
  ),
  categoryCount: categories.value?.length || 0,
  skillCount: skills.value?.length || 0,
}));
const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    month: "short",
    day: "numeric",
  });
};
useHead({ title: "管理后台" });
</script>
