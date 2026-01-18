<template>
  <div class="min-h-screen flex flex-col bg-white">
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
            {{ toast.message }}
          </div>
        </TransitionGroup>
      </div>
    </Teleport>

    <!-- Navigation -->
    <header
      class="sticky top-0 z-50 bg-white/95 backdrop-blur border-b border-gray-100"
    >
      <nav class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="flex items-center justify-between h-14">
          <!-- Logo -->
          <NuxtLink to="/" class="flex items-center gap-2">
            <div
              class="w-8 h-8 rounded-lg bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center shadow-md"
            >
              <span class="text-white font-bold text-sm">P</span>
            </div>
            <span class="font-bold text-gray-900">个人官网</span>
          </NuxtLink>

          <!-- Desktop Nav -->
          <div class="hidden md:flex items-center gap-1">
            <NuxtLink
              v-for="item in navItems"
              :key="item.path"
              :to="item.path"
              class="px-4 py-2 rounded-lg text-sm font-medium transition-colors"
              :class="
                isActive(item.path)
                  ? 'text-cyan-500 bg-cyan-50'
                  : 'text-gray-600 hover:text-gray-900 hover:bg-gray-50'
              "
            >
              {{ item.name }}
            </NuxtLink>
          </div>

          <!-- Actions -->
          <div class="flex items-center gap-3">
            <template v-if="authStore.isLoggedIn">
              <NuxtLink to="/admin" class="btn btn-primary btn-sm"
                >管理后台</NuxtLink
              >
            </template>
            <template v-else>
              <NuxtLink to="/login" class="btn btn-ghost btn-sm">登录</NuxtLink>
            </template>

            <button
              @click="mobileOpen = !mobileOpen"
              class="md:hidden p-2 text-gray-600 hover:bg-gray-100 rounded-lg"
            >
              <svg
                v-if="!mobileOpen"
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
              <svg
                v-else
                class="w-5 h-5"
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
            </button>
          </div>
        </div>
      </nav>

      <!-- Mobile Menu -->
      <div
        v-if="mobileOpen"
        class="md:hidden border-t border-gray-100 bg-white"
      >
        <div class="px-4 py-3 space-y-1">
          <NuxtLink
            v-for="item in navItems"
            :key="item.path"
            :to="item.path"
            class="block px-4 py-2 rounded-lg text-sm font-medium"
            :class="
              isActive(item.path) ? 'text-cyan-500 bg-cyan-50' : 'text-gray-600'
            "
            @click="mobileOpen = false"
          >
            {{ item.name }}
          </NuxtLink>
        </div>
      </div>
    </header>

    <!-- Main Content -->
    <main class="flex-1">
      <slot />
    </main>

    <!-- Footer -->
    <footer class="border-t border-gray-100 bg-gray-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6 py-10">
        <div
          class="flex flex-col sm:flex-row items-center justify-between gap-4"
        >
          <div class="flex items-center gap-2">
            <div
              class="w-7 h-7 rounded-lg bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center"
            >
              <span class="text-white font-bold text-xs">P</span>
            </div>
            <span class="text-sm text-gray-500"
              >© {{ new Date().getFullYear() }} 个人官网</span
            >
          </div>
          <p class="text-sm text-gray-400">基于 Nuxt 3 + Spring Boot 构建</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
const route = useRoute();
const authStore = useAuthStore();
const mobileOpen = ref(false);
const { toasts } = useToast();

const navItems = [
  { name: "首页", path: "/" },
  { name: "关于我", path: "/about" },
  { name: "技术文章", path: "/articles" },
];

const isActive = (path: string) => {
  if (path === "/") return route.path === "/";
  return route.path.startsWith(path);
};

watch(
  () => route.path,
  () => {
    mobileOpen.value = false;
  },
);
</script>
