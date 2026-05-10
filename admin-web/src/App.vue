<script setup>
</script>

<template>
  <router-view />
</template>

<style>
/* 与全局 style.css 一致，保证路由切换时底部不露白 */
html,
body,
#app {
  margin: 0;
  min-height: 100%;
  min-height: 100svh;
}
</style>
