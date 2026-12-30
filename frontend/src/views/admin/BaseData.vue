<template>
  <el-card>
    <template #header>
      <div class="bar">
        <b>基础数据</b>
        <span class="tip">管理员可在此维护教师、专业、班级、课程，并查看课程成绩统计</span>
      </div>
    </template>

    <el-tabs v-model="active">
      <el-tab-pane label="教师" name="teacher">
        <div class="toolbar">
          <el-button type="success" size="small" @click="openAdd('teacher')">新增教师</el-button>
        </div>
        <el-table :data="teachers" border stripe size="small" class="data-table">
          <el-table-column prop="username" label="账号" width="110" />
          <el-table-column prop="realName" label="姓名" width="110" />
          <el-table-column prop="gender" label="性别" width="80" />
          <el-table-column prop="phone" label="电话" min-width="120" />
          <el-table-column prop="email" label="邮箱" min-width="160" />
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button size="small" type="primary" link @click="openEdit('teacher', row)">修改</el-button>
              <el-button size="small" type="danger" link @click="onDelete('teacher', row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="专业" name="major">
        <div class="toolbar">
          <el-button type="success" size="small" @click="openAdd('major')">新增专业</el-button>
        </div>
        <el-table :data="majors" border stripe size="small" class="data-table">
          <el-table-column prop="majorId" label="专业编号" width="100" />
          <el-table-column prop="majorName" label="专业名称" min-width="180" />
          <el-table-column prop="college" label="所属学院" min-width="180" />
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button size="small" type="primary" link @click="openEdit('major', row)">修改</el-button>
              <el-button size="small" type="danger" link @click="onDelete('major', row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="班级" name="clazz">
        <div class="toolbar">
          <el-button type="success" size="small" @click="openAdd('clazz')">新增班级</el-button>
        </div>
        <el-table :data="classes" border stripe size="small" class="data-table">
          <el-table-column prop="classId" label="班级编号" width="100" />
          <el-table-column prop="className" label="班级名称" min-width="160" />
          <el-table-column label="所属专业" min-width="150">
            <template #default="{ row }">{{ majorName(row.majorId) }}</template>
          </el-table-column>
          <el-table-column prop="grade" label="年级" width="90" />
          <el-table-column prop="headTeacher" label="班主任" min-width="100" />
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button size="small" type="primary" link @click="openEdit('clazz', row)">修改</el-button>
              <el-button size="small" type="danger" link @click="onDelete('clazz', row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="课程" name="course">
        <div class="toolbar">
          <el-button type="success" size="small" @click="openAdd('course')">新增课程</el-button>
        </div>
        <el-table :data="courses" border stripe size="small" class="data-table">
          <el-table-column prop="courseId" label="课程编号" width="100" />
          <el-table-column prop="courseName" label="课程名称" min-width="160" />
          <el-table-column prop="credit" label="学分" width="80" />
          <el-table-column prop="hours" label="学时" width="80" />
          <el-table-column label="授课教师" min-width="110">
            <template #default="{ row }">{{ teacherName(row.teacherId) }}</template>
          </el-table-column>
          <el-table-column label="上课班级" min-width="140">
            <template #default="{ row }">{{ className(row.classId) }}</template>
          </el-table-column>
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button size="small" type="primary" link @click="openEdit('course', row)">修改</el-button>
              <el-button size="small" type="danger" link @click="onDelete('course', row)">删除</el-button>
            </template>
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

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="92%">
      <el-form :model="form" label-width="80px">
        <template v-if="editType === 'teacher'">
          <el-form-item label="账号">
            <el-input v-model="form.username" :disabled="isEdit" />
          </el-form-item>
          <el-form-item :label="isEdit ? '新密码' : '密码'">
            <el-input v-model="form.password" :placeholder="isEdit ? '留空不修改' : '默认 123456'" />
          </el-form-item>
          <el-form-item label="姓名">
            <el-input v-model="form.realName" />
          </el-form-item>
          <el-form-item label="性别">
            <el-radio-group v-model="form.gender">
              <el-radio value="男">男</el-radio>
              <el-radio value="女">女</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="电话">
            <el-input v-model="form.phone" />
          </el-form-item>
          <el-form-item label="邮箱">
            <el-input v-model="form.email" />
          </el-form-item>
        </template>

        <template v-else-if="editType === 'major'">
          <el-form-item label="专业名称">
            <el-input v-model="form.majorName" />
          </el-form-item>
          <el-form-item label="所属学院">
            <el-input v-model="form.college" />
          </el-form-item>
        </template>

        <template v-else-if="editType === 'clazz'">
          <el-form-item label="班级名称">
            <el-input v-model="form.className" />
          </el-form-item>
          <el-form-item label="所属专业">
            <el-select v-model="form.majorId" placeholder="请选择专业">
              <el-option v-for="m in majors" :key="m.majorId"
                         :label="m.majorName" :value="m.majorId" />
            </el-select>
          </el-form-item>
          <el-form-item label="年级">
            <el-input v-model="form.grade" placeholder="如 2024" />
          </el-form-item>
          <el-form-item label="班主任">
            <el-input v-model="form.headTeacher" />
          </el-form-item>
        </template>

        <template v-else-if="editType === 'course'">
          <el-form-item label="课程名称">
            <el-input v-model="form.courseName" />
          </el-form-item>
          <el-form-item label="学分">
            <el-input-number v-model="form.credit" :min="0" :max="20" :step="0.5" />
          </el-form-item>
          <el-form-item label="学时">
            <el-input-number v-model="form.hours" :min="0" :max="200" />
          </el-form-item>
          <el-form-item label="授课教师">
            <el-select v-model="form.teacherId" placeholder="请选择教师">
              <el-option v-for="t in teachers" :key="t.userId"
                         :label="t.realName" :value="t.userId" />
            </el-select>
          </el-form-item>
          <el-form-item label="所属专业">
            <el-select v-model="form.majorId" placeholder="请选择专业">
              <el-option v-for="m in majors" :key="m.majorId"
                         :label="m.majorName" :value="m.majorId" />
            </el-select>
          </el-form-item>
          <el-form-item label="上课班级">
            <el-select v-model="form.classId" placeholder="请选择班级">
              <el-option v-for="c in classes" :key="c.classId"
                         :label="c.className" :value="c.classId" />
            </el-select>
          </el-form-item>
        </template>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="onSave">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../api/request'

const active = ref('teacher')
const teachers = ref([])
const majors = ref([])
const classes = ref([])
const courses = ref([])
const statsCourseId = ref(null)
const stats = ref(null)

const dialogVisible = ref(false)
const isEdit = ref(false)
const editType = ref('teacher')
const form = reactive({})

const labels = { teacher: '教师', major: '专业', clazz: '班级', course: '课程' }
const ids = { teacher: 'userId', major: 'majorId', clazz: 'classId', course: 'courseId' }
const dialogTitle = computed(() => (isEdit.value ? '修改' : '新增') + labels[editType.value])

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

const loadAll = async () => {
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
}

const resetForm = () => {
  Object.keys(form).forEach(k => delete form[k])
}

const openAdd = type => {
  editType.value = type
  isEdit.value = false
  resetForm()
  if (type === 'teacher') form.gender = '男'
  if (type === 'course') {
    form.credit = 3
    form.hours = 48
  }
  dialogVisible.value = true
}

const openEdit = (type, row) => {
  editType.value = type
  isEdit.value = true
  resetForm()
  Object.assign(form, row)
  if (type === 'teacher') form.password = ''
  dialogVisible.value = true
}

const onSave = async () => {
  const type = editType.value
  if (isEdit.value) {
    await request.put(`/api/admin/${type === 'clazz' ? 'classes' : type + 's'}/${form[ids[type]]}`, form)
  } else {
    const url = { teacher: 'teachers', major: 'majors', clazz: 'classes', course: 'courses' }[type]
    await request.post(`/api/admin/${url}`, form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadAll()
}

const onDelete = (type, row) => {
  const url = { teacher: 'teachers', major: 'majors', clazz: 'classes', course: 'courses' }[type]
  const name = { teacher: row.realName, major: row.majorName, clazz: row.className, course: row.courseName }[type]
  ElMessageBox.confirm(`确定删除${labels[type]} ${name} 吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/${url}/${row[ids[type]]}`)
      ElMessage.success('删除成功')
      loadAll()
    })
}

onMounted(loadAll)
</script>

<style scoped>
.bar { display: flex; justify-content: space-between; align-items: center; }
.tip { color: #909399; font-size: 12px; }
.toolbar { margin-bottom: 8px; }
.data-table { margin-top: 2px; }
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
