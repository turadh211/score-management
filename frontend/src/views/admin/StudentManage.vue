<template>
  <el-card>
    <template #header>
      <div class="bar">
        <b>学生管理</b>
        <el-button type="success" size="small" @click="openAdd">新增</el-button>
      </div>
    </template>

    <el-input v-model="realName" placeholder="按姓名搜索" clearable size="small"
              @keyup.enter="loadData" @clear="loadData" />
    <el-button type="primary" size="small" class="search-btn" @click="loadData">查询</el-button>

    <el-table :data="tableData" border stripe size="small" class="data-table">
      <el-table-column prop="username" label="账号" width="90" />
      <el-table-column prop="realName" label="姓名" width="80" />
      <el-table-column prop="phone" label="电话" min-width="105" />
      <el-table-column label="操作" width="120">
        <template #default="{ row }">
          <el-button size="small" type="primary" link @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" link @click="onDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" small background layout="total, prev, pager, next"
                   :total="total" :page-size="size" :current-page="page"
                   @current-change="onPageChange" />

    <el-dialog v-model="dialogVisible" :title="isEdit ? '修改学生' : '新增学生'" width="92%">
      <el-form :model="form" label-width="70px">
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
        <el-form-item label="班级">
          <el-select v-model="form.classId" placeholder="请选择班级">
            <el-option v-for="c in classes" :key="c.classId"
                       :label="c.className" :value="c.classId" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="onSave">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../api/request'

const tableData = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const realName = ref('')
const classes = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({})

const loadData = async () => {
  const res = await request.get('/api/admin/students', {
    params: { page: page.value, size: size.value, realName: realName.value }
  })
  tableData.value = res.data.list
  total.value = res.data.total
}

const onPageChange = p => {
  page.value = p
  loadData()
}

const resetForm = () => {
  Object.keys(form).forEach(k => delete form[k])
  form.gender = '男'
}

const openAdd = () => {
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

const openEdit = row => {
  isEdit.value = true
  resetForm()
  Object.assign(form, row, { password: '' })
  dialogVisible.value = true
}

const onSave = async () => {
  if (isEdit.value) {
    await request.put(`/api/admin/students/${form.userId}`, form)
  } else {
    await request.post('/api/admin/students', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadData()
}

const onDelete = row => {
  ElMessageBox.confirm(`确定删除学生 ${row.realName} 吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    await request.delete(`/api/admin/students/${row.userId}`)
    ElMessage.success('删除成功')
    loadData()
  })
}

onMounted(async () => {
  const res = await request.get('/api/admin/classes')
  classes.value = res.data
  loadData()
})
</script>

<style scoped>
.bar { display: flex; justify-content: space-between; align-items: center; }
.search-btn { margin-top: 10px; }
.data-table { margin-top: 10px; }
.pager { margin-top: 14px; justify-content: flex-end; }
</style>