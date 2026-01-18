export const useApi = () => {
  const config = useRuntimeConfig();
  const authStore = useAuthStore();

  // SSR时使用内部地址，客户端使用公开地址
  const getBaseUrl = () => {
    if (import.meta.server) {
      // 服务端渲染时使用 Docker 内部网络地址
      return process.env.NUXT_API_INTERNAL || "http://backend:8080";
    }
    // 客户端使用公开地址
    return config.public.apiBase;
  };

  const request = async <T>(url: string, options: any = {}): Promise<T> => {
    const headers: Record<string, string> = {
      "Content-Type": "application/json; charset=utf-8",
      Accept: "application/json; charset=utf-8",
      ...options.headers,
    };

    if (authStore.token) {
      headers["Authorization"] = `Bearer ${authStore.token}`;
    }

    const baseUrl = getBaseUrl();

    const response = await $fetch<{ code: number; message: string; data: T }>(
      `${baseUrl}${url}`,
      {
        ...options,
        headers,
      },
    );

    if (response.code !== 200) {
      throw new Error(response.message);
    }

    return response.data;
  };

  return {
    get: <T>(url: string, params?: Record<string, any>) =>
      request<T>(url, { method: "GET", params }),

    post: <T>(url: string, body?: any) =>
      request<T>(url, { method: "POST", body }),

    put: <T>(url: string, body?: any) =>
      request<T>(url, { method: "PUT", body }),

    delete: <T>(url: string) => request<T>(url, { method: "DELETE" }),
  };
};
