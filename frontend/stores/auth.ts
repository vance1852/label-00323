import { defineStore } from "pinia";

interface User {
  id: number;
  username: string;
  nickname: string;
  avatar: string;
  email: string;
  bio: string;
}

interface AuthState {
  token: string | null;
  user: User | null;
}

export const useAuthStore = defineStore("auth", {
  state: (): AuthState => ({
    token: null,
    user: null,
  }),

  getters: {
    isLoggedIn: (state) => !!state.token,
  },

  actions: {
    setAuth(token: string, user: Partial<User>) {
      this.token = token;
      this.user = user as User;
      if (import.meta.client) {
        localStorage.setItem("token", token);
        localStorage.setItem("user", JSON.stringify(user));
      }
    },

    logout() {
      this.token = null;
      this.user = null;
      if (import.meta.client) {
        localStorage.removeItem("token");
        localStorage.removeItem("user");
      }
    },

    initAuth() {
      if (import.meta.client) {
        const token = localStorage.getItem("token");
        const user = localStorage.getItem("user");
        if (token && user) {
          this.token = token;
          this.user = JSON.parse(user);
        }
      }
    },
  },
});
