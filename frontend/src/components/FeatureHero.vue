<template>
  <section class="feature-hero">
    <div class="feature-copy">
      <span>{{ eyebrow }}</span>
      <h2>{{ title }}</h2>
      <p>{{ description }}</p>
    </div>
    <div class="feature-image-wrap">
      <img :src="image" :alt="title" class="feature-image" />
    </div>
  </section>
</template>

<script setup>
defineProps({
  eyebrow: {
    type: String,
    default: '数字化养殖工作台'
  },
  title: {
    type: String,
    required: true
  },
  description: {
    type: String,
    required: true
  },
  image: {
    type: String,
    required: true
  }
})
</script>
