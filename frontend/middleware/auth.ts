export default defineNuxtRouteMiddleware((to) => {
  const authStore = useAuthStore();

  // 初始化认证状态
  if (import.meta.client) {
    authStore.initAuth();
  }

  // 需要认证的路由
  const protectedRoutes = ["/admin", "/admin/articles", "/admin/profile"];

  if (protectedRoutes.some((route) => to.path.startsWith(route))) {
    if (!authStore.isLoggedIn) {
      return navigateTo("/login");
    }
  }

  // 已登录用户访问登录页
  if (to.path === "/login" && authStore.isLoggedIn) {
    return navigateTo("/admin");
  }
});
