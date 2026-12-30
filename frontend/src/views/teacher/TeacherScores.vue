<template>
  <el-card>
    <template #header>
      <div class="bar">
        <b>成绩录入</b>
      </div>
    </template>

    <el-select v-model="courseId" placeholder="选择课程" size="small" style="width: 100%"
               @change="onCourseChange">
      <el-option v-for="c in courses" :key="c.courseId"
                 :label="c.courseName" :value="c.courseId" />
    </el-select>

    <el-table v-if="rows.length" :data="rows" border size="small" class="data-table">
      <el-table-column prop="realName" label="姓名" width="54" />
      <el-table-column label="平时" width="80">
        <template #default="{ row }">
          <el-input-number v-model="row.usualScore" :min="0" :max="100" :precision="1"
                           size="small" controls-position="right" class="num-input" />
        </template>
      </el-table-column>
      <el-table-column label="期末" width="80">
        <template #default="{ row }">
          <el-input-number v-model="row.examScore" :min="0" :max="100" :precision="1"
                           size="small" controls-position="right" class="num-input" />
        </template>
      </el-table-column>
      <el-table-column label="总评/等级" width="62">
        <template #default="{ row }">
          <div>{{ preview(row).total }}</div>
          <el-tag :type="tagType(preview(row).grade)" size="small">{{ preview(row).grade }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="50">
        <template #default="{ row }">
          <el-button size="small" type="primary" link @click="saveRow(row)">保存</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-empty v-else description="请先选择课程" :image-size="80" />
  </el-card>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../api/request'

const courses = ref([])
const courseId = ref(null)
const rows = ref([])

const onCourseChange = async () => {
  const [stuRes, scoreRes] = await Promise.all([
    request.get(`/api/teacher/courses/${courseId.value}/students`),
    request.get(`/api/teacher/courses/${courseId.value}/scores`)
  ])
  const existing = {}
  scoreRes.data.forEach(s => { existing[s.studentId] = s })
  rows.value = stuRes.data.map(u => {
    const s = existing[u.userId] || {}
    return {
      userId: u.userId,
      username: u.username,
      realName: u.realName,
      usualScore: s.usualScore ?? null,
      examScore: s.examScore ?? null,
      scoreId: s.scoreId
    }
  })
}

const preview = row => {
  if (row.usualScore == null || row.examScore == null) {
    return { total: '-', grade: '不及格' }
  }
  const raw = row.usualScore * 0.3 + row.examScore * 0.7
  return { total: raw.toFixed(1), grade: gradeOf(raw) }
}

const gradeOf = raw => {
  if (raw >= 90) return '优秀'
  if (raw >= 80) return '良好'
  if (raw >= 70) return '中等'
  if (raw >= 60) return '及格'
  return '不及格'
}

const tagType = grade => ({
  优秀: 'success', 良好: '', 中等: 'warning', 及格: 'info', 不及格: 'danger'
}[grade])

const saveRow = async row => {
  if (row.usualScore == null || row.examScore == null) {
    ElMessage.warning('请填写完整成绩')
    return
  }
  await request.post('/api/teacher/scores', {
    studentId: row.userId,
    courseId: courseId.value,
    usualScore: row.usualScore,
    examScore: row.examScore
  })
  ElMessage.success('保存成功')
  onCourseChange()
}

onMounted(async () => {
  const res = await request.get('/api/teacher/courses')
  courses.value = res.data
})
</script>

<style scoped>
.bar { display: flex; justify-content: space-between; align-items: center; }
.data-table { margin-top: 12px; }
.num-input { width: 72px; }
</style>