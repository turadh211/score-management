<template>
  <el-card>
    <template #header><b>我的成绩</b></template>
    <el-table :data="scores" border stripe size="small">
      <el-table-column prop="courseName" label="课程名称" min-width="108" />
      <el-table-column prop="usualScore" label="平时" width="54" align="center" />
      <el-table-column prop="examScore" label="期末" width="54" align="center" />
      <el-table-column prop="totalScore" label="总评" width="54" align="center" />
      <el-table-column label="等级" width="58" align="center">
        <template #default="{ row }">
          <el-tag :type="tagType(row.grade)" size="small">{{ row.grade }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import request from '../../api/request'

const scores = ref([])

const tagType = grade => ({
  优秀: 'success', 良好: '', 中等: 'warning', 及格: 'info', 不及格: 'danger'
}[grade])

onMounted(async () => {
  const res = await request.get('/api/student/scores')
  scores.value = res.data
})
</script>