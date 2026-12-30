<template>
  <el-card>
    <template #header>
      <div class="bar">
        <b>基础数据</b>
        <span class="tip">教师、专业、班级、课程由初始化脚本导入，此处用于查看；学生信息在“学生管理”里维护</span>
      </div>
    </template>

    <el-tabs v-model="active">
      <el-tab-pane label="教师" name="teacher">
        <el-table :data="teachers" border stripe size="small" class="data-table">
          <el-table-column prop="username" label="账号" width="110" />
          <el-table-column prop="realName" label="姓名" width="110" />
          <el-table-column prop="gender" label="性别" width="80" />
          <el-table-column prop="phone" label="电话" min-width="130" />
          <el-table-column prop="email" label="邮箱" min-width="170" />
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="专业" name="major">
        <el-table :data="majors" border stripe size="small" class="data-table">
          <el-table-column prop="majorId" label="专业编号" width="110" />
          <el-table-column prop="majorName" label="专业名称" min-width="180" />
          <el-table-column prop="college" label="所属学院" min-width="180" />
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="班级" name="clazz">
        <el-table :data="classes" border stripe size="small" class="data-table">
          <el-table-column prop="classId" label="班级编号" width="110" />
          <el-table-column prop="className" label="班级名称" min-width="160" />
          <el-table-column label="所属专业" min-width="160">
            <template #default="{ row }">{{ majorName(row.majorId) }}</template>
          </el-table-column>
          <el-table-column prop="grade" label="年级" width="90" />
          <el-table-column prop="headTeacher" label="班主任" min-width="110" />
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="课程" name="course">
        <el-table :data="courses" border stripe size="small" class="data-table">
          <el-table-column prop="courseId" label="课程编号" width="110" />
          <el-table-column prop="courseName" label="课程名称" min-width="180" />
          <el-table-column prop="credit" label="学分" width="90" />
          <el-table-column prop="hours" label="学时" width="90" />
          <el-table-column label="授课教师" min-width="120">
            <template #default="{ row }">{{ teacherName(row.teacherId) }}</template>
          </el-table-column>
          <el-table-column label="上课班级" min-width="150">
            <template #default="{ row }">{{ className(row.classId) }}</template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="成绩统计" name="stats">
        <div class="stats-head">
          <span class="label">选择课程：</span>
          <el-select v-model="statsCourseId" placeholder="请选择课程" size="small" style="width: 220px"
                     @change="loadStats">
            <el-option v-for="c in courses" :key="c.courseId"
                       :label="c.courseName" :value="c.courseId" />
          </el-select>
        </div>

        <div v-if="stats" class="stat-row">
          <div class="stat-box">
            <div class="num">{{ value('total_count', 'totalCount') }}</div>
            <div class="name">参与人数</div>
          </div>
          <div class="stat-box">
            <div class="num">{{ value('avg_score', 'avgScore') }}</div>
            <div class="name">平均分</div>
          </div>
          <div class="stat-box">
            <div class="num">{{ value('max_score', 'maxScore') }}</div>
            <div class="name">最高分</div>
          </div>
          <div class="stat-box">
            <div class="num">{{ value('min_score', 'minScore') }}</div>
            <div class="name">最低分</div>
          </div>
          <div class="stat-box">
            <div class="num">{{ value('fail_count', 'failCount') }}</div>
            <div class="name">不及格人数</div>
          </div>
          <div class="stat-box warn">
            <div class="num">{{ value('fail_rate', 'failRate') }}%</div>
            <div class="name">不及格率</div>
          </div>
        </div>
        <div v-else class="empty">选择课程后显示统计结果</div>
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import request from '../../api/request'

const active = ref('teacher')
const teachers = ref([])
const majors = ref([])
const classes = ref([])
const courses = ref([])
const statsCourseId = ref(null)
const stats = ref(null)

const majorName = id => (majors.value.find(m => m.majorId === id)?.majorName || '-')
const className = id => (classes.value.find(c => c.classId === id)?.className || '-')
const teacherName = id => (teachers.value.find(t => t.userId === id)?.realName || '-')

const value = (snake, camel) => {
  if (!stats.value) return '-'
  const v = stats.value[snake] !== undefined ? stats.value[snake] : stats.value[camel]
  return v === null || v === undefined ? '-' : v
}

const loadStats = async () => {
  const res = await request.get(`/api/stats/course/${statsCourseId.value}`)
  stats.value = res.data
}

onMounted(async () => {
  const [t, m, c, co] = await Promise.all([
    request.get('/api/admin/teachers'),
    request.get('/api/admin/majors'),
    request.get('/api/admin/classes'),
    request.get('/api/admin/courses')
  ])
  teachers.value = t.data || []
  majors.value = m.data || []
  classes.value = c.data || []
  courses.value = co.data || []
})
</script>

<style scoped>
.bar { display: flex; justify-content: space-between; align-items: center; }
.tip { color: #909399; font-size: 12px; }
.data-table { margin-top: 6px; }
.stats-head { margin: 4px 0 14px; }
.label { font-size: 13px; color: #606266; }
.stat-row { display: flex; gap: 12px; flex-wrap: wrap; }
.stat-box {
  min-width: 120px;
  flex: 1;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  padding: 14px 10px;
  text-align: center;
  background: #fafafa;
}
.stat-box .num { font-size: 22px; font-weight: bold; color: #409eff; }
.stat-box .name { margin-top: 6px; font-size: 13px; color: #606266; }
.stat-box.warn .num { color: #f56c6c; }
.empty { color: #909399; font-size: 13px; }
</style>
