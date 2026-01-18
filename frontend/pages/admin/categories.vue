<template>
  <div>
    <div class="flex items-center justify-between mb-6">
      <h1 class="text-2xl font-bold text-gray-900">分类管理</h1>
      <button @click="openEditor()" class="btn btn-primary">新建分类</button>
    </div>

    <div class="grid sm:grid-cols-2 lg:grid-cols-3 gap-4">
      <div
        v-for="cat in categories"
        :key="cat.id"
        class="card p-5 group border-2 border-dashed border-gray-200 hover:border-primary-300 transition-colors"
      >
        <div class="flex items-start justify-between mb-3">
          <h3 class="font-medium text-gray-900">{{ cat.name }}</h3>
          <div
            class="flex gap-1 opacity-0 group-hover:opacity-100 transition-opacity"
          >
            <button
              @click="openEditor(cat)"
              class="p-1 text-gray-400 hover:text-primary-500"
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
                  stroke-width="1.5"
                  d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"
                />
              </svg>
            </button>
            <button
              @click="deleteCategory(cat.id)"
              class="p-1 text-gray-400 hover:text-red-500"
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
                  stroke-width="1.5"
                  d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
                />
              </svg>
            </button>
          </div>
        </div>
        <p class="text-sm text-gray-500 mb-3">
          {{ cat.description || "暂无描述" }}
        </p>
        <div class="text-sm text-primary-500">
          {{ cat.articleCount || 0 }} 篇文章
        </div>
      </div>
    </div>
    <div
      v-if="!categories?.length"
      class="card p-12 text-center text-gray-400 border-2 border-dashed"
    >
      暂无分类
    </div>

    <Teleport to="body">
      <div
        v-if="showEditor"
        class="fixed inset-0 bg-black/50 flex items-center justify-center z-50 p-4"
      >
        <div class="bg-white rounded-2xl w-full max-w-md">
          <div
            class="flex items-center justify-between p-5 border-b border-gray-100"
          >
            <h2 class="text-lg font-semibold text-gray-900">
              {{ editingCategory ? "编辑" : "新建" }}分类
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
          <form @submit.prevent="saveCategory" class="p-5 space-y-4">
            <div>
              <label class="label">名称</label
              ><input v-model="form.name" type="text" class="input" required />
            </div>
            <div>
              <label class="label">描述</label
              ><textarea
                v-model="form.description"
                class="input"
                rows="2"
              ></textarea>
            </div>
            <div>
              <label class="label">排序</label
              ><input
                v-model.number="form.sortOrder"
                type="number"
                class="input"
              />
            </div>
            <div class="flex justify-end gap-3 pt-2">
              <button
                type="button"
                @click="showEditor = false"
                class="btn btn-secondary"
              >
                取消
              </button>
              <button type="submit" class="btn btn-primary" :disabled="saving">
                {{ saving ? "保存中..." : "保存" }}
              </button>
            </div>
          </form>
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
const editingCategory = ref<any>(null);
const saving = ref(false);
const form = reactive({ name: "", description: "", sortOrder: 0 });
const { data: categories, refresh } = await useAsyncData("adminCats", () =>
  api.get<any[]>("/api/categories"),
);
const openEditor = (cat?: any) => {
  editingCategory.value = cat || null;
  form.name = cat?.name || "";
  form.description = cat?.description || "";
  form.sortOrder = cat?.sortOrder || 0;
  showEditor.value = true;
};
const saveCategory = async () => {
  saving.value = true;
  try {
    if (editingCategory.value) {
      await api.put(`/api/categories/${editingCategory.value.id}`, form);
    } else {
      await api.post("/api/categories", form);
    }
    showEditor.value = false;
    toast.success("保存成功");
    await refresh();
  } catch (e: any) {
    toast.error(e.message || "保存失败");
  } finally {
    saving.value = false;
  }
};
const deleteCategory = async (id: number) => {
  if (!confirm("确定删除吗？")) return;
  try {
    await api.delete(`/api/categories/${id}`);
    toast.success("删除成功");
    await refresh();
  } catch (e: any) {
    toast.error(e.message || "删除失败");
  }
};
useHead({ title: "分类管理" });
</script>
