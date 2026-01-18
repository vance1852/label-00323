<template>
  <div>
    <div class="flex items-center justify-between mb-6">
      <h1 class="text-2xl font-bold text-gray-900">文章管理</h1>
      <button @click="openEditor()" class="btn btn-primary">新建文章</button>
    </div>
    <div class="card overflow-hidden">
      <!-- 桌面端表格 -->
      <table class="w-full hidden sm:table">
        <thead>
          <tr class="border-b border-gray-100">
            <th class="text-left text-sm font-medium text-gray-500 px-5 py-3">
              标题
            </th>
            <th class="text-left text-sm font-medium text-gray-500 px-5 py-3">
              状态
            </th>
            <th class="text-left text-sm font-medium text-gray-500 px-5 py-3">
              阅读量
            </th>
            <th class="text-right text-sm font-medium text-gray-500 px-5 py-3">
              操作
            </th>
          </tr>
        </thead>
        <tbody class="divide-y divide-gray-100">
          <tr
            v-for="article in articles"
            :key="article.id"
            class="hover:bg-gray-50"
          >
            <td class="px-5 py-4">
              <div class="flex items-center gap-3">
                <img
                  v-if="article.coverImage"
                  :src="article.coverImage"
                  class="w-12 h-8 object-cover rounded"
                />
                <div
                  v-else
                  class="w-12 h-8 bg-gray-100 rounded flex items-center justify-center"
                >
                  <svg
                    class="w-4 h-4 text-gray-300"
                    fill="none"
                    stroke="currentColor"
                    viewBox="0 0 24 24"
                  >
                    <path
                      stroke-linecap="round"
                      stroke-linejoin="round"
                      stroke-width="2"
                      d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"
                    />
                  </svg>
                </div>
                <div>
                  <div class="font-medium text-gray-900">
                    {{ article.title }}
                  </div>
                  <div class="text-sm text-gray-500 mt-0.5">
                    {{ article.categoryName || "-" }}
                  </div>
                </div>
              </div>
            </td>
            <td class="px-5 py-4">
              <span
                class="tag"
                :class="article.status === 1 ? 'tag-solid' : ''"
                >{{ article.status === 1 ? "已发布" : "草稿" }}</span
              >
            </td>
            <td class="px-5 py-4 text-gray-600">
              {{ article.viewCount }}
            </td>
            <td class="px-5 py-4 text-right">
              <button
                @click="openEditor(article)"
                class="text-gray-400 hover:text-cyan-500 p-1"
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
                    stroke-width="1.5"
                    d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"
                  />
                </svg>
              </button>
              <button
                @click="deleteArticle(article.id)"
                class="text-gray-400 hover:text-red-500 p-1 ml-1"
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
                    stroke-width="1.5"
                    d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
                  />
                </svg>
              </button>
            </td>
          </tr>
        </tbody>
      </table>

      <!-- 移动端卡片列表 -->
      <div class="sm:hidden divide-y divide-gray-100">
        <div
          v-for="article in articles"
          :key="article.id"
          class="p-4 flex items-start gap-3"
        >
          <img
            v-if="article.coverImage"
            :src="article.coverImage"
            class="w-16 h-12 object-cover rounded flex-shrink-0"
          />
          <div
            v-else
            class="w-16 h-12 bg-gray-100 rounded flex items-center justify-center flex-shrink-0"
          >
            <svg
              class="w-5 h-5 text-gray-300"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"
              />
            </svg>
          </div>
          <div class="flex-1 min-w-0">
            <div class="font-medium text-gray-900 truncate">
              {{ article.title }}
            </div>
            <div class="flex items-center gap-2 mt-1">
              <span class="text-xs text-gray-500">{{
                article.categoryName || "-"
              }}</span>
              <span
                class="tag text-xs"
                :class="article.status === 1 ? 'tag-solid' : ''"
              >
                {{ article.status === 1 ? "已发布" : "草稿" }}
              </span>
            </div>
            <div class="text-xs text-gray-400 mt-1">
              阅读 {{ article.viewCount }}
            </div>
          </div>
          <div class="flex items-center gap-1 flex-shrink-0">
            <button
              @click="openEditor(article)"
              class="text-gray-400 hover:text-cyan-500 p-1.5"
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
                  stroke-width="1.5"
                  d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"
                />
              </svg>
            </button>
            <button
              @click="deleteArticle(article.id)"
              class="text-gray-400 hover:text-red-500 p-1.5"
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
                  stroke-width="1.5"
                  d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
                />
              </svg>
            </button>
          </div>
        </div>
      </div>

      <div v-if="!articles?.length" class="p-12 text-center text-gray-400">
        暂无文章
      </div>
    </div>

    <!-- 编辑弹窗 -->
    <Teleport to="body">
      <div
        v-if="showEditor"
        class="fixed inset-0 bg-black/50 flex items-center justify-center z-50 p-4"
      >
        <div
          class="bg-white rounded-2xl w-full max-w-3xl max-h-[90vh] overflow-hidden flex flex-col"
        >
          <div
            class="flex items-center justify-between p-5 border-b border-gray-100"
          >
            <h2 class="text-lg font-semibold text-gray-900">
              {{ editingArticle ? "编辑文章" : "新建文章" }}
            </h2>
            <button
              @click="showEditor = false"
              class="text-gray-400 hover:text-gray-900"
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
                  stroke-width="1.5"
                  d="M6 18L18 6M6 6l12 12"
                />
              </svg>
            </button>
          </div>
          <div class="flex-1 overflow-y-auto p-5 space-y-4">
            <div>
              <label class="label">标题</label>
              <input v-model="form.title" type="text" class="input" required />
            </div>
            <div class="grid grid-cols-2 gap-4">
              <div>
                <label class="label">分类</label>
                <select v-model="form.categoryId" class="input">
                  <option :value="null">请选择</option>
                  <option
                    v-for="cat in categories"
                    :key="cat.id"
                    :value="cat.id"
                  >
                    {{ cat.name }}
                  </option>
                </select>
              </div>
              <div>
                <label class="label">状态</label>
                <select v-model="form.status" class="input">
                  <option :value="0">草稿</option>
                  <option :value="1">已发布</option>
                </select>
              </div>
            </div>
            <div>
              <label class="label">封面图片链接</label>
              <input
                v-model="form.coverImage"
                type="url"
                class="input"
                placeholder="https://example.com/image.jpg"
              />
              <p class="text-xs text-gray-400 mt-1">
                推荐使用 Unsplash 等免费图片，比例建议 2:1
              </p>
              <div v-if="form.coverImage" class="mt-2">
                <img
                  :src="form.coverImage"
                  class="h-24 object-cover rounded-lg"
                  @error="form.coverImage = ''"
                />
              </div>
            </div>
            <div>
              <label class="label">摘要</label>
              <textarea
                v-model="form.summary"
                class="input"
                rows="2"
              ></textarea>
            </div>
            <div>
              <label class="label">内容 (Markdown)</label>
              <textarea
                v-model="form.content"
                class="input font-mono text-sm"
                rows="10"
                required
              ></textarea>
            </div>
          </div>
          <div
            class="flex justify-end gap-3 p-5 border-t border-gray-100 bg-gray-50"
          >
            <button @click="showEditor = false" class="btn btn-ghost">
              取消
            </button>
            <button
              @click="saveArticle"
              class="btn btn-primary"
              :disabled="saving"
            >
              {{ saving ? "保存中..." : "保存" }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
definePageMeta({ layout: "admin", middleware: "auth" });
const api = useApi();
const toast = useToast();
const showEditor = ref(false);
const editingArticle = ref<any>(null);
const saving = ref(false);
const form = reactive({
  title: "",
  summary: "",
  content: "",
  coverImage: "",
  categoryId: null as number | null,
  status: 1,
});

const { data: articlesData, refresh: fetchArticles } = await useAsyncData(
  "manageArticles",
  () => api.get<any>("/api/articles", { size: 100 }),
);
const { data: categories } = await useAsyncData("manageCategories", () =>
  api.get<any[]>("/api/categories"),
);
const articles = computed(() => articlesData.value?.records || []);

const openEditor = (article?: any) => {
  editingArticle.value = article || null;
  if (article) {
    form.title = article.title;
    form.summary = article.summary || "";
    form.content = article.content;
    form.coverImage = article.coverImage || "";
    form.categoryId = article.categoryId;
    form.status = article.status;
  } else {
    form.title = "";
    form.summary = "";
    form.content = "";
    form.coverImage = "";
    form.categoryId = null;
    form.status = 1;
  }
  showEditor.value = true;
};

const saveArticle = async () => {
  saving.value = true;
  try {
    if (editingArticle.value) {
      await api.put(`/api/articles/${editingArticle.value.id}`, form);
    } else {
      await api.post("/api/articles", form);
    }
    showEditor.value = false;
    toast.success("保存成功");
    await fetchArticles();
  } catch (e: any) {
    toast.error(e.message || "保存失败");
  } finally {
    saving.value = false;
  }
};

const deleteArticle = async (id: number) => {
  if (!confirm("确定删除这篇文章吗？")) return;
  try {
    await api.delete(`/api/articles/${id}`);
    toast.success("删除成功");
    await fetchArticles();
  } catch (e: any) {
    toast.error(e.message || "删除失败");
  }
};

useHead({ title: "文章管理" });
</script>
