<template>
  <div
    class="min-h-[calc(100vh-56px)] flex items-center justify-center py-12 px-4 bg-gradient-to-br from-cyan-50 via-white to-blue-50"
  >
    <div class="w-full max-w-sm animate-fade-up">
      <div class="card p-8">
        <!-- 头部 -->
        <div class="text-center mb-8">
          <div
            class="w-14 h-14 mx-auto mb-4 rounded-2xl bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center shadow-lg"
          >
            <svg
              class="w-7 h-7 text-white"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"
              />
            </svg>
          </div>
          <h1 class="text-xl font-bold text-gray-900">欢迎回来</h1>
          <p class="text-gray-500 text-sm mt-1">登录您的管理账户</p>
        </div>

        <!-- 表单 -->
        <form @submit.prevent="handleLogin" class="space-y-4">
          <div>
            <label class="label">用户名</label>
            <input
              v-model="form.username"
              type="text"
              class="input"
              placeholder="请输入用户名"
              required
            />
          </div>

          <div>
            <label class="label">密码</label>
            <div class="relative">
              <input
                v-model="form.password"
                :type="showPassword ? 'text' : 'password'"
                class="input pr-10"
                placeholder="请输入密码"
                required
              />
              <button
                type="button"
                @click="showPassword = !showPassword"
                class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-gray-600"
              >
                <svg
                  v-if="!showPassword"
                  class="w-5 h-5"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="1.5"
                    d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"
                  />
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="1.5"
                    d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"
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
                    stroke-width="1.5"
                    d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.88 9.88l-3.29-3.29m7.532 7.532l3.29 3.29M3 3l3.59 3.59m0 0A9.953 9.953 0 0112 5c4.478 0 8.268 2.943 9.543 7a10.025 10.025 0 01-4.132 5.411m0 0L21 21"
                  />
                </svg>
              </button>
            </div>
          </div>

          <div
            v-if="error"
            class="p-3 bg-red-50 border border-red-100 rounded-xl text-red-600 text-sm"
          >
            {{ error }}
          </div>

          <button
            type="submit"
            class="btn btn-primary w-full py-3"
            :disabled="loading"
          >
            {{ loading ? "登录中..." : "登录" }}
          </button>
        </form>

        <!-- 演示账号 -->
        <div class="mt-6 p-3 bg-cyan-50 rounded-xl border border-cyan-100">
          <p class="text-sm text-gray-600 text-center">
            演示账号：<code class="text-cyan-600 font-medium">admin</code> /
            <code class="text-cyan-600 font-medium">admin123</code>
          </p>
        </div>
      </div>

      <div class="mt-6 text-center">
        <NuxtLink to="/" class="text-sm text-gray-500 hover:text-cyan-500"
          >← 返回首页</NuxtLink
        >
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
const router = useRouter();
const authStore = useAuthStore();
const api = useApi();

const form = reactive({ username: "", password: "" });
const showPassword = ref(false);
const loading = ref(false);
const error = ref("");

const handleLogin = async () => {
  loading.value = true;
  error.value = "";
  try {
    const res = await api.post<any>("/api/auth/login", form);
    authStore.setAuth(res.token, {
      username: res.username,
      nickname: res.nickname,
      avatar: res.avatar,
    });
    router.push("/admin");
  } catch (e: any) {
    error.value = e.message || "用户名或密码错误";
  } finally {
    loading.value = false;
  }
};

definePageMeta({ middleware: "auth" });
useHead({ title: "登录 - 个人官网" });
</script>
