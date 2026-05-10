<template>
  <div class="category-tree">
    <el-tree
      :data="treeData"
      :props="treeProps"
      :expand-on-click-node="false"
      :default-expand-all="true"
      node-key="id"
    >
      <template #default="{ node, data }">
        <div class="tree-node">
          <span class="node-name">{{ data.name }}</span>
          <div class="node-actions">
            <el-button type="primary" link size="small" @click.stop="handleEdit(data)">
              编辑
            </el-button>
            <el-button type="info" link size="small" @click.stop="handleAdd(data)">
              添加子分类
            </el-button>
            <el-button type="danger" link size="small" @click.stop="handleDelete(data)">
              删除
            </el-button>
          </div>
        </div>
      </template>
    </el-tree>
  </div>
</template>

<script setup>
import { defineProps, defineEmits } from 'vue'

const props = defineProps({
  treeData: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['edit', 'add', 'delete'])

const treeProps = {
  children: 'children',
  label: 'name'
}

function handleEdit(data) {
  emit('edit', data)
}

function handleAdd(data) {
  emit('add', data)
}

function handleDelete(data) {
  emit('delete', data)
}
</script>

<style scoped>
.category-tree {
  width: 100%;
}

.tree-node {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding-right: 10px;
}

.node-name {
  flex: 1;
  font-size: 14px;
}

.node-actions {
  display: flex;
  gap: 8px;
}

/* 缩进效果 */
:deep(.el-tree-node__content) {
  padding-left: 10px !important;
}

:deep(.el-tree-node__children) {
  margin-left: 20px !important;
}
</style>
