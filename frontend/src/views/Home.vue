<template>
  <el-card>
    <template #header><b>系统简介</b></template>
    <p>本系统基于 Spring Boot + Vue 3 + MySQL + MyBatis 开发，分为管理员、教师、学生三种角色。</p>
    <el-descriptions :column="1" border>
      <el-descriptions-item label="管理员">维护学生、教师、专业、班级、课程等基础数据，查看课程成绩统计</el-descriptions-item>
      <el-descriptions-item label="教师">查看自己讲授的课程，按班级录入和修改学生成绩</el-descriptions-item>
      <el-descriptions-item label="学生">查看本人各门课程的平时成绩、期末成绩、总评和等级</el-descriptions-item>
    </el-descriptions>
    <p class="rule">总评成绩 = 平时成绩 × 30% + 期末成绩 × 70%，按未取整的原始总评分划分等级。</p>
  </el-card>
</template>

<style scoped>
.rule { margin-top: 16px; color: #e6a23c; }
</style>