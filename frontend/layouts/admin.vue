<template>
  <div class="min-h-screen bg-gray-50">
    <!-- Toast -->
    <Teleport to="body">
      <div class="fixed top-4 right-4 z-[100] space-y-2">
        <TransitionGroup name="toast">
          <div
            v-for="toast in toasts"
            :key="toast.id"
            class="px-4 py-3 rounded-xl shadow-lg text-sm font-medium flex items-center gap-2 min-w-[200px]"
            :class="{
              'bg-green-500 text-white': toast.type === 'success',
              'bg-red-500 text-white': toast.type === 'error',
              'bg-gray-800 text-white': toast.type === 'info',
            }"
          >
            <svg
              v-if="toast.type === 'success'"
              class="w-4 h-4"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M5 13l4 4L19 7"
              />
            </svg>
            <svg
              v-else-if="toast.type === 'error'"
              class="w-4 h-4"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M6 18L18 6M6 6l12 12"
              />
            </svg>
            {{ toast.message }}
          </div>
        </TransitionGroup>
      </div>
    </Teleport>

    <!-- Header -->
    <header class="sticky top-0 z-50 bg-white border-b border-gray-200">
      <div class="flex items-center justify-between h-14 px-4">
        <div class="flex items-center gap-3">
          <button
            @click="sidebarOpen = !sidebarOpen"
            class="lg:hidden p-1.5 text-gray-500 hover:text-gray-900"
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
                d="M4 6h16M4 12h16M4 18h16"
              />
            </svg>
          </button>
          <NuxtLink to="/admin" class="flex items-center gap-2">
            <div
              class="w-7 h-7 rounded-lg bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center"
            >
              <span class="text-white font-bold text-xs">P</span>
            </div>
            <span class="font-semibold text-gray-900 hidden sm:block"
              >管理后台</span
            >
          </NuxtLink>
        </div>

        <div class="flex items-center gap-3">
          <NuxtLink
            to="/"
            target="_blank"
            class="text-sm text-gray-500 hover:text-cyan-500 hidden sm:block"
          >
            查看网站 →
          </NuxtLink>
          <div class="flex items-center gap-2">
            <div
              class="w-8 h-8 rounded-lg bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center text-white text-sm font-medium"
            >
              {{ authStore.user?.nickname?.charAt(0) || "A" }}
            </div>
            <span class="text-sm text-gray-700 hidden sm:block">{{
              authStore.user?.nickname || "管理员"
            }}</span>
          </div>
          <button
            @click="handleLogout"
            class="p-1.5 text-gray-400 hover:text-red-500"
            title="退出登录"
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
                d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"
              />
            </svg>
          </button>
        </div>
      </div>
    </header>

    <div class="flex">
      <div
        v-if="sidebarOpen"
        class="fixed inset-0 bg-black/20 z-40 lg:hidden"
        @click="sidebarOpen = false"
      ></div>

      <aside
        class="fixed lg:sticky top-14 left-0 z-40 w-56 h-[calc(100vh-56px)] bg-white border-r border-gray-200 transition-transform lg:translate-x-0"
        :class="sidebarOpen ? 'translate-x-0' : '-translate-x-full'"
      >
        <nav class="p-3 space-y-1">
          <NuxtLink
            v-for="item in menuItems"
            :key="item.path"
            :to="item.path"
            class="flex items-center gap-2.5 px-3 py-2 text-sm rounded-lg transition-colors"
            :class="
              isActive(item.path)
                ? 'bg-cyan-50 text-cyan-600 font-medium'
                : 'text-gray-600 hover:bg-gray-50'
            "
            @click="sidebarOpen = false"
          >
            <component :is="item.icon" class="w-4 h-4" />
            {{ item.name }}
          </NuxtLink>
        </nav>
      </aside>

      <main class="flex-1 min-h-[calc(100vh-56px)] p-4 lg:p-6">
        <div class="max-w-4xl mx-auto">
          <slot />
        </div>
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h } from "vue";

const route = useRoute();
const router = useRouter();
const authStore = useAuthStore();
const sidebarOpen = ref(false);
const { toasts } = useToast();

const IconChart = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z",
      }),
    ],
  );
const IconArticle = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z",
      }),
    ],
  );
const IconFolder = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M3 7v10a2 2 0 002 2h14a2 2 0 002-2V9a2 2 0 00-2-2h-6l-2-2H5a2 2 0 00-2 2z",
      }),
    ],
  );
const IconSkill = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M13 10V3L4 14h7v7l9-11h-7z",
      }),
    ],
  );
const IconUser = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z",
      }),
    ],
  );
const IconBriefcase = () =>
  h(
    "svg",
    {
      class: "w-4 h-4",
      fill: "none",
      stroke: "currentColor",
      viewBox: "0 0 24 24",
    },
    [
      h("path", {
        "stroke-linecap": "round",
        "stroke-linejoin": "round",
        "stroke-width": "1.5",
        d: "M21 13.255A23.931 23.931 0 0112 15c-3.183 0-6.22-.62-9-1.745M16 6V4a2 2 0 00-2-2h-4a2 2 0 00-2 2v2m4 6h.01M5 20h14a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z",
      }),
    ],
  );

const menuItems = [
  { name: "概览", path: "/admin", icon: IconChart },
  { name: "文章管理", path: "/admin/articles", icon: IconArticle },
  { name: "分类管理", path: "/admin/categories", icon: IconFolder },
  { name: "技能管理", path: "/admin/skills", icon: IconSkill },
  { name: "工作经历", path: "/admin/experiences", icon: IconBriefcase },
  { name: "个人资料", path: "/admin/profile", icon: IconUser },
];

const isActive = (path: string) => {
  if (path === "/admin") return route.path === "/admin";
  return route.path.startsWith(path);
};

const handleLogout = () => {
  authStore.logout();
  router.push("/login");
};

watch(
  () => route.path,
  () => {
    sidebarOpen.value = false;
  },
);

definePageMeta({ middleware: "auth" });
</script>
