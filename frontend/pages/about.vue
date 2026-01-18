<template>
  <div>
    <!-- Compact Hero -->
    <section class="py-14 bg-gradient-to-br from-cyan-50 via-white to-blue-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <div class="grid lg:grid-cols-3 gap-10 items-center">
          <!-- Avatar -->
          <div class="flex justify-center lg:justify-start">
            <div
              class="w-40 h-40 rounded-full bg-gradient-to-br from-cyan-400 to-blue-500 p-1 shadow-xl"
            >
              <div
                class="w-full h-full rounded-full bg-white flex items-center justify-center"
              >
                <span class="text-5xl font-bold text-gradient">{{
                  (profile?.nickname || "D").charAt(0)
                }}</span>
              </div>
            </div>
          </div>

          <!-- Info -->
          <div class="lg:col-span-2 text-center lg:text-left">
            <h1 class="text-3xl font-bold text-gray-900 mb-3">
              {{ profile?.nickname || "开发者" }}
            </h1>
            <p class="text-gray-600 leading-relaxed mb-5 max-w-xl">
              {{
                profile?.bio ||
                "全栈开发工程师，热衷于解决复杂问题并创造优雅的解决方案。"
              }}
            </p>

            <div
              class="flex flex-wrap justify-center lg:justify-start gap-3 mb-5"
            >
              <div
                class="px-4 py-2 rounded-xl bg-white border border-gray-100 shadow-sm"
              >
                <span class="text-xl font-bold text-gradient">8+</span>
                <span class="text-sm text-gray-500 ml-1">年经验</span>
              </div>
              <div
                class="px-4 py-2 rounded-xl bg-white border border-gray-100 shadow-sm"
              >
                <span class="text-xl font-bold text-gradient">{{
                  skills?.length || 0
                }}</span>
                <span class="text-sm text-gray-500 ml-1">技术栈</span>
              </div>
              <div
                class="px-4 py-2 rounded-xl bg-white border border-gray-100 shadow-sm"
              >
                <span class="text-xl font-bold text-gradient">50+</span>
                <span class="text-sm text-gray-500 ml-1">项目</span>
              </div>
            </div>

            <div class="flex flex-wrap justify-center lg:justify-start gap-3">
              <button
                v-if="profile?.email"
                @click="copyEmail"
                class="btn btn-primary btn-sm cursor-pointer"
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
                    stroke-width="2"
                    d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"
                  />
                </svg>
                联系我
              </button>
              <a
                v-if="profile?.github"
                :href="profile.github"
                target="_blank"
                class="btn btn-outline btn-sm"
              >
                <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24">
                  <path
                    d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"
                  />
                </svg>
                GitHub
              </a>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 技能 -->
    <section class="py-14">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <h2 class="text-2xl font-bold text-gray-900 mb-8 text-center">
          技术能力
        </h2>

        <div class="grid md:grid-cols-2 gap-6">
          <div
            v-for="category in skillCategories"
            :key="category.name"
            class="card p-5"
          >
            <h3 class="font-bold text-gray-900 mb-4 flex items-center gap-2">
              <span
                class="w-8 h-8 rounded-lg bg-gradient-to-br from-cyan-400 to-blue-500 flex items-center justify-center"
              >
                <svg
                  class="w-4 h-4 text-white"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M13 10V3L4 14h7v7l9-11h-7z"
                  />
                </svg>
              </span>
              {{ category.name }}
            </h3>
            <div class="space-y-3">
              <div v-for="skill in category.skills" :key="skill.id">
                <div class="flex items-center justify-between mb-1">
                  <div class="flex items-center gap-2">
                    <Icon
                      :name="skill.icon || 'ph:code'"
                      class="text-cyan-500"
                    />
                    <span class="text-sm text-gray-700">{{ skill.name }}</span>
                  </div>
                  <span class="text-sm font-semibold text-gradient"
                    >{{ skill.proficiency }}%</span
                  >
                </div>
                <div class="progress-bar">
                  <div
                    class="progress-bar-fill"
                    :style="{ width: `${skill.proficiency}%` }"
                  ></div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 工作经历 -->
    <section class="py-14 bg-gray-50">
      <div class="max-w-6xl mx-auto px-4 sm:px-6">
        <h2 class="text-2xl font-bold text-gray-900 mb-8 text-center">
          工作经历
        </h2>

        <div class="max-w-3xl mx-auto space-y-4">
          <div
            v-for="exp in experiences"
            :key="exp.id"
            class="card p-5 hover:shadow-lg transition-shadow"
          >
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
              <div class="flex-1">
                <div class="flex flex-wrap items-center gap-2 mb-1">
                  <h3 class="font-bold text-gray-900">{{ exp.position }}</h3>
                  <span class="text-cyan-500 font-medium"
                    >@ {{ exp.company }}</span
                  >
                </div>
                <p class="text-xs text-gray-400 mb-2">
                  {{ formatDate(exp.startDate) }} -
                  {{ exp.endDate ? formatDate(exp.endDate) : "至今" }}
                </p>
                <p class="text-sm text-gray-600 leading-relaxed">
                  {{ exp.description }}
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA -->
    <section class="py-12 bg-gradient-to-r from-cyan-500 to-blue-600">
      <div class="max-w-4xl mx-auto px-4 sm:px-6 text-center">
        <h2 class="text-2xl font-bold text-white mb-3">期待与您合作</h2>
        <p class="text-cyan-100 mb-5">
          如果您有任何问题或合作意向，欢迎随时联系我
        </p>
        <button
          v-if="profile?.email"
          @click="copyEmail"
          class="inline-flex items-center gap-2 px-6 py-3 bg-white text-cyan-600 rounded-xl font-semibold hover:bg-cyan-50 transition-colors shadow-lg cursor-pointer"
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
              d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"
            />
          </svg>
          联系我
        </button>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
const api = useApi();
const toast = useToast();

const { data: profile } = await useAsyncData("aboutProfile", () =>
  api.get<any>("/api/profile"),
);
const { data: skills } = await useAsyncData("aboutSkills", () =>
  api.get<any[]>("/api/skills"),
);
const { data: experiences } = await useAsyncData("experiences", () =>
  api.get<any[]>("/api/experiences"),
);

const skillCategories = computed(() => {
  if (!skills.value) return [];
  const categories: Record<string, { name: string; skills: any[] }> = {};
  skills.value.forEach((skill) => {
    const cat = skill.category || "其他";
    if (!categories[cat]) {
      categories[cat] = { name: cat, skills: [] };
    }
    categories[cat].skills.push(skill);
  });
  return Object.values(categories);
});

const copyEmail = async () => {
  if (profile.value?.email) {
    await navigator.clipboard.writeText(profile.value.email);
    toast.success("邮箱地址已复制");
  }
};

const formatDate = (date: string) => {
  if (!date) return "";
  return new Date(date).toLocaleDateString("zh-CN", {
    year: "numeric",
    month: "short",
  });
};

useHead({ title: "关于我 - 个人官网" });
</script>
