<template>
  <div class="home-container">
    <div class="card home-card">
      <div class="welcome-text">
        欢迎您，{{ user.name }} 进入超市管理系统！
      </div>

      <img
          src="../../assets/imgs/home.png"
          alt="首页背景"
          class="home-img"
      />
    </div>
  </div>
</template>

<script setup>
const user = JSON.parse(localStorage.getItem('user') || '{}')
</script>

<style scoped>
/* 页面整体居中 */
.home-container {
  display: flex;
  justify-content: center;
  padding: 30px;
}

/* 首页卡片 */
.home-card {
  width: 100%;
  max-width: 1100px;   /* 关键：限制最大宽度 */
  padding: 30px;
  box-sizing: border-box;
}

/* 欢迎文字 */
.welcome-text {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

/* 首页图片 */
.home-img {
  width: 100%;
  max-height: 420px;   /* 控制高度，不会太大 */
  object-fit: contain; /* 保证不变形 */
}
</style>
