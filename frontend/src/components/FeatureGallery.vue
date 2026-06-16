<template>
  <section class="surface feature-gallery">
    <div class="gallery-head">
      <div>
        <h3>全流程功能图谱</h3>
        <p>从圈舍配置到出栏统计，每个模块都对应真实业务场景。</p>
      </div>
    </div>
    <div class="feature-grid">
      <router-link v-for="item in featureVisuals" :key="item.title" :to="item.to" class="feature-tile">
        <img :src="item.image" :alt="item.title" />
        <div>
          <strong>{{ item.title }}</strong>
          <span>{{ item.caption }}</span>
        </div>
      </router-link>
    </div>
  </section>
</template>

<script setup>
import { featureVisuals } from '../assets/visuals'
</script>
