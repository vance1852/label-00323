<template>
  <div>
    <div class="flex items-center justify-between mb-6">
      <h1 class="text-2xl font-bold text-gray-900">工作经历</h1>
      <button @click="openEditor()" class="btn btn-primary">添加经历</button>
    </div>

    <div class="space-y-4">
      <div v-for="exp in experiences" :key="exp.id" class="card p-5">
        <div class="flex items-start justify-between">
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
            <div>
              <h3 class="font-bold text-gray-900">{{ exp.position }}</h3>
              <p class="text-cyan-500 font-medium">{{ exp.company }}</p>
              <p class="text-sm text-gray-400 mt-1">
                {{ formatDate(exp.startDate) }} -
                {{ exp.endDate ? formatDate(exp.endDate) : "至今" }}
              </p>
              <p class="text-sm text-gray-600 mt-2 leading-relaxed">
                {{ exp.description }}
              </p>
            </div>
          </div>
          <div class="flex items-center gap-1">
            <button
              @click="openEditor(exp)"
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
              @click="deleteExp(exp.id)"
              class="text-gray-400 hover:text-red-500 p-1"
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
    </div>

    <div
      v-if="!experiences?.length"
      class="card p-12 text-center text-gray-400"
    >
      暂无工作经历
    </div>

    <!-- 编辑弹窗 -->
    <Teleport to="body">
      <div
        v-if="showEditor"
        class="fixed inset-0 bg-black/50 flex items-center justify-center z-50 p-4"
      >
        <div class="bg-white rounded-2xl w-full max-w-lg overflow-hidden">
          <div
            class="flex items-center justify-between p-5 border-b border-gray-100"
          >
            <h2 class="text-lg font-semibold text-gray-900">
              {{ editingExp ? "编辑经历" : "添加经历" }}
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
          <div class="p-5 space-y-4">
            <div>
              <label class="label">公司名称</label>
              <input
                v-model="form.company"
                type="text"
                class="input"
                required
              />
            </div>
            <div>
              <label class="label">职位</label>
              <input
                v-model="form.position"
                type="text"
                class="input"
                required
              />
            </div>
            <div class="grid grid-cols-2 gap-4">
              <div>
                <label class="label">开始日期</label>
                <input
                  v-model="form.startDate"
                  type="date"
                  class="input"
                  required
                />
              </div>
              <div>
                <label class="label">结束日期</label>
                <input
                  v-model="form.endDate"
                  type="date"
                  class="input"
                  placeholder="留空表示至今"
                />
                <p class="text-xs text-gray-400 mt-1">留空表示至今</p>
              </div>
            </div>
            <div>
              <label class="label">工作描述</label>
              <textarea
                v-model="form.description"
                class="input"
                rows="4"
              ></textarea>
            </div>
          </div>
          <div
            class="flex justify-end gap-3 p-5 border-t border-gray-100 bg-gray-50"
          >
            <button @click="showEditor = false" class="btn btn-ghost">
              取消
            </button>
            <button @click="saveExp" class="btn btn-primary" :disabled="saving">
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
const editingExp = ref<any>(null);
const saving = ref(false);
const form = reactive({
  company: "",
  position: "",
  description: "",
  startDate: "",
  endDate: "",
  sortOrder: 0,
});

const { data: experiences, refresh: fetchExperiences } = await useAsyncData(
  "manageExperiences",
  () => api.get<any[]>("/api/experiences"),
);

const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    year: "numeric",
    month: "short",
  });
};

const openEditor = (exp?: any) => {
  editingExp.value = exp || null;
  if (exp) {
    form.company = exp.company;
    form.position = exp.position;
    form.description = exp.description || "";
    form.startDate = exp.startDate;
    form.endDate = exp.endDate || "";
    form.sortOrder = exp.sortOrder || 0;
  } else {
    form.company = "";
    form.position = "";
    form.description = "";
    form.startDate = "";
    form.endDate = "";
    form.sortOrder = 0;
  }
  showEditor.value = true;
};

const saveExp = async () => {
  saving.value = true;
  try {
    const data = { ...form, endDate: form.endDate || null };
    if (editingExp.value) {
      await api.put(`/api/experiences/${editingExp.value.id}`, data);
    } else {
      await api.post("/api/experiences", data);
    }
    showEditor.value = false;
    toast.success("保存成功");
    await fetchExperiences();
  } catch (e: any) {
    toast.error(e.message || "保存失败");
  } finally {
    saving.value = false;
  }
};

const deleteExp = async (id: number) => {
  if (!confirm("确定删除这条工作经历吗？")) return;
  try {
    await api.delete(`/api/experiences/${id}`);
    toast.success("删除成功");
    await fetchExperiences();
  } catch (e: any) {
    toast.error(e.message || "删除失败");
  }
};

useHead({ title: "工作经历管理" });
</script>
