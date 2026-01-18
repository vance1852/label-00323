<template>
  <div>
    <h1 class="text-2xl font-bold text-gray-900 mb-6">个人资料</h1>
    <form @submit.prevent="saveProfile" class="space-y-6">
      <div class="card p-5 space-y-5 border-2 border-dashed border-gray-200">
        <h2 class="font-medium text-gray-900">基本信息</h2>
        <div class="grid sm:grid-cols-2 gap-4">
          <div>
            <label class="label">昵称</label
            ><input v-model="form.nickname" type="text" class="input" />
          </div>
          <div>
            <label class="label">邮箱</label
            ><input v-model="form.email" type="email" class="input" />
          </div>
        </div>
        <div>
          <label class="label">个人简介</label
          ><textarea v-model="form.bio" class="input" rows="3"></textarea>
        </div>
        <div>
          <label class="label">头像链接</label
          ><input v-model="form.avatar" type="url" class="input" />
        </div>
      </div>
      <div class="card p-5 space-y-5 border-2 border-dashed border-gray-200">
        <h2 class="font-medium text-gray-900">社交链接</h2>
        <div>
          <label class="label">GitHub</label
          ><input
            v-model="form.github"
            type="url"
            class="input"
            placeholder="https://github.com/..."
          />
        </div>
        <div>
          <label class="label">LinkedIn</label
          ><input
            v-model="form.linkedin"
            type="url"
            class="input"
            placeholder="https://linkedin.com/in/..."
          />
        </div>
        <div>
          <label class="label">Twitter</label
          ><input
            v-model="form.twitter"
            type="url"
            class="input"
            placeholder="https://twitter.com/..."
          />
        </div>
      </div>
      <div class="flex justify-end">
        <button type="submit" class="btn btn-primary" :disabled="saving">
          {{ saving ? "保存中..." : "保存修改" }}
        </button>
      </div>
    </form>
  </div>
</template>

<script setup lang="ts">
definePageMeta({ layout: "admin", middleware: "auth" });
const api = useApi();
const toast = useToast();
const saving = ref(false);
const form = reactive({
  nickname: "",
  email: "",
  bio: "",
  avatar: "",
  github: "",
  linkedin: "",
  twitter: "",
});
await useAsyncData("adminProfile", async () => {
  const data = await api.get<any>("/api/profile");
  if (data) {
    form.nickname = data.nickname || "";
    form.email = data.email || "";
    form.bio = data.bio || "";
    form.avatar = data.avatar || "";
    form.github = data.github || "";
    form.linkedin = data.linkedin || "";
    form.twitter = data.twitter || "";
  }
  return data;
});
const saveProfile = async () => {
  saving.value = true;
  try {
    await api.put("/api/profile", form);
    toast.success("保存成功");
  } catch (e: any) {
    toast.error(e.message || "保存失败");
  } finally {
    saving.value = false;
  }
};
useHead({ title: "个人资料" });
</script>
