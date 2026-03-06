<template>
  <div class="orders">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>订单管理</span>
        </div>
      </template>
      <el-table :data="tableData" style="width: 100%">
        <el-table-column prop="id" label="订单号" width="180" />
        <el-table-column prop="customer" label="客户" />
        <el-table-column prop="amount" label="金额" width="120">
          <template #default="scope">
            ¥{{ scope.row.amount }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="150">
          <template #default>
            <el-button type="primary" size="small">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const tableData = ref([
  { id: 'ORD2024001', customer: '张三', amount: 5999, status: '已支付', createTime: '2024-01-15 10:30:00' },
  { id: 'ORD2024002', customer: '李四', amount: 14999, status: '待发货', createTime: '2024-01-15 11:15:00' },
  { id: 'ORD2024003', customer: '王五', amount: 1999, status: '已发货', createTime: '2024-01-15 14:20:00' },
  { id: 'ORD2024004', customer: '赵六', amount: 4799, status: '已完成', createTime: '2024-01-14 09:00:00' }
])

const getStatusType = (status: string) => {
  const types: Record<string, string> = {
    '已支付': 'success',
    '待发货': 'warning',
    '已发货': 'primary',
    '已完成': 'info'
  }
  return types[status] || 'info'
}
</script>

<style scoped>
.orders {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>