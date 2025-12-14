<template>
  <div>
    <!-- 左右分栏布局：左侧售出订单(sell表) / 右侧进货订单(purchase表) -->
    <el-row :gutter="20" style="margin-bottom: 10px">
      <!-- 左侧：售出订单（sell表） -->
      <el-col :span="12">
        <div class="card">
          <div style="font-size: 16px; font-weight: bold; margin-bottom: 10px">
            售出订单
          </div>
          <!-- 售出订单查询栏 + 新增按钮 -->
          <div style="margin-bottom: 10px; display: flex; align-items: center; flex-wrap: wrap; gap: 8px">
            <el-input
                prefix-icon="Search"
                style="width: 200px"
                v-model="sellData.orderNo"
                placeholder="请输入售出订单编号查询"
            />
            <el-button type="primary" plain round @click="loadSellOrders">查询</el-button>
            <el-button type="info" plain round @click="resetSell">重置</el-button>
            <el-button type="primary" plain round icon="Plus" @click="handleAddSell">新增售出订单</el-button>
          </div>

          <!-- 售出订单表格（sell表） -->
          <el-table :data="sellData.tableData" style="width: 100%">
            <el-table-column prop="id" label="序号" width="70"/>
            <el-table-column prop="name" label="商品名称"/>
            <el-table-column prop="count" label="售出数量"/>
            <el-table-column prop="total" label="订单总价"/>
            <el-table-column prop="orderNo" label="订单编号"/>
            <el-table-column prop="customerName" label="客户名称"/>
            <el-table-column prop="time" label="售出时间"/>
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button type="primary" :icon="Edit" circle @click="handleEditSell(scope.row)"></el-button>
                <el-button type="danger" :icon="Delete" circle @click="deleteSell(scope.row.id)"></el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 售出订单分页 -->
          <div style="margin-top: 10px" v-if="sellData.total">
            <el-pagination
                @current-change="(page) => changeSellPage(page)"
                background
                layout="prev, pager, next"
                :page-size="sellData.pageSize"
                v-model:current-page="sellData.pageNum"
                :total="sellData.total"
            />
          </div>
        </div>
      </el-col>

      <!-- 右侧：进货订单（purchase表） -->
      <el-col :span="12">
        <div class="card">
          <div style="font-size: 16px; font-weight: bold; margin-bottom: 10px">
            进货订单
          </div>
          <!-- 进货订单查询栏 + 新增按钮 -->
          <div style="margin-bottom: 10px; display: flex; align-items: center; flex-wrap: wrap; gap: 8px">
            <el-input
                prefix-icon="Search"
                style="width: 200px"
                v-model="purchaseData.orderNo"
                placeholder="请输入进货订单编号查询"
            />
            <el-button type="primary" plain round @click="loadPurchaseOrders">查询</el-button>
            <el-button type="info" plain round @click="resetPurchase">重置</el-button>
            <el-button type="primary" plain round icon="Plus" @click="handleAddPurchase">新增进货订单</el-button>
          </div>

          <!-- 进货订单表格（purchase表） -->
          <el-table :data="purchaseData.tableData" style="width: 100%">
            <el-table-column prop="id" label="序号" width="70"/>
            <el-table-column prop="name" label="商品名称"/>
            <el-table-column prop="count" label="进货数量"/>
            <el-table-column prop="total" label="订单总价"/>
            <el-table-column prop="orderNo" label="订单编号"/>
            <el-table-column prop="supplierName" label="供货商"/>
            <el-table-column prop="time" label="进货时间"/>
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button type="primary" :icon="Edit" circle @click="handleEditPurchase(scope.row)"></el-button>
                <el-button type="danger" :icon="Delete" circle @click="deletePurchase(scope.row.id)"></el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 进货订单分页 -->
          <div style="margin-top: 10px" v-if="purchaseData.total">
            <el-pagination
                @current-change="(page) => changePurchasePage(page)"
                background
                layout="prev, pager, next"
                :page-size="purchaseData.pageSize"
                v-model:current-page="purchaseData.pageNum"
                :total="purchaseData.total"
            />
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 售出订单新增/编辑弹窗 -->
    <el-dialog width="35%" v-model="sellData.formVisible" :title="sellData.form.id ? '编辑售出订单' : '新增售出订单'" destroy-on-close>
      <el-form :model="sellData.form" ref="sellFormRef" :rules="sellRules" label-width="100px" label-position="right" style="padding-right: 40px">
        <el-form-item label="商品名称" prop="goodsId"> <!-- 修正：prop改为goodsId -->
          <el-select
              v-model="sellData.form.goodsId"
              placeholder="请选择商品"
              style="width: 100%"
          >
            <el-option
                v-for="item in sellData.goodsList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="售出数量" prop="count">
          <el-input v-model="sellData.form.count" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="订单总价" prop="total">
          <el-input v-model="sellData.form.total" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="sellData.form.orderNo" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="客户名称" prop="customerName">
          <el-input v-model="sellData.form.customerName" autocomplete="off" placeholder="请输入客户名称"/>
        </el-form-item>
        <el-form-item label="售出时间" prop="time">
          <el-date-picker
              style="width: 100%"
              v-model="sellData.form.time"
              type="date"
              placeholder="请选择日期"
              value-format="YYYY-MM-DD"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="sellData.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveSell">保 存</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 进货订单新增/编辑弹窗 -->
    <el-dialog width="35%" v-model="purchaseData.formVisible" :title="purchaseData.form.id ? '编辑进货订单' : '新增进货订单'" destroy-on-close>
      <el-form :model="purchaseData.form" ref="purchaseFormRef" :rules="purchaseRules" label-width="100px" label-position="right" style="padding-right: 40px">
        <el-form-item label="商品名称" prop="goodsId"> <!-- 修正：prop改为goodsId -->
          <el-select
              v-model="purchaseData.form.goodsId"
              placeholder="请选择商品"
              style="width: 100%"
          >
            <el-option
                v-for="item in purchaseData.goodsList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="进货数量" prop="count">
          <el-input v-model="purchaseData.form.count" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="订单总价" prop="total">
          <el-input v-model="purchaseData.form.total" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="purchaseData.form.orderNo" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="供货商" prop="supplierId">
          <el-select v-model="purchaseData.form.supplierId" placeholder="请选择供货商" style="width: 100%">
            <el-option v-for="item in purchaseData.supplierData" :key="item.id" :label="item.name" :value="item.id"/>
          </el-select>
        </el-form-item>
        <el-form-item label="进货时间" prop="time">
          <el-date-picker
              style="width: 100%"
              v-model="purchaseData.form.time"
              type="date"
              placeholder="请选择日期"
              value-format="YYYY-MM-DD"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="purchaseData.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="savePurchase">保 存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue"
import request from "@/utils/request";
import { Delete, Edit, Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from "element-plus";

// ========== 售出订单（sell表）相关数据 & 方法 ==========
const sellData = reactive({
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 7,
  total: 0,
  orderNo: null,
  goodsList: [] // 新增：存储商品列表
})

// 售出订单表单校验规则
const sellRules = reactive({
  goodsId: [
    { required: true, message: '请选择商品', trigger: 'blur' }
  ],
  count: [{ required: true, message: '请输入售出数量', trigger: 'blur' }],
  total: [{ required: true, message: '请输入订单总价', trigger: 'blur' }],
  orderNo: [{ required: true, message: '请输入订单编号', trigger: 'blur' }],
  customerName: [{ required: true, message: '请输入客户名称', trigger: 'blur' }],
  time: [{ required: true, message: '请选择售出时间', trigger: 'blur' }]
})

const sellFormRef = ref()

// 加载售出订单列表
const loadSellOrders = () => {
  request.get('/sells/selectPage', {
    params: {
      pageNum: sellData.pageNum,
      pageSize: sellData.pageSize,
      orderNo: sellData.orderNo
    }
  }).then(res => {
    if (res.code === '200') {
      sellData.tableData = res.data?.list || []
      sellData.total = res.data?.total
    }
  })
}

// 加载所有商品（用于下拉选择）
const loadGoods = () => {
  console.log("开始调用商品列表接口"); // 加日志：看方法是否执行
  request.get('/goods/selectName')
      .then(res => {
        console.log("商品接口返回数据：", res); // 加日志：看接口返回内容
        if (res.code === '200') {
          sellData.goodsList = res.data;
          console.log("赋值后的goodsList：", sellData.goodsList); // 看是否赋值成功
        } else {
          console.log("接口返回code不是200：", res.code);
        }
      })
      .catch(err => {
        console.error("商品接口请求失败：", err); // 加日志：看是否请求报错
      });
}

// 在初始化时调用（和loadSupplier等方法一起）
loadGoods()

// 新增售出订单
const handleAddSell = () => {
  sellData.form = {}
  sellData.formVisible = true
}

// 编辑售出订单
const handleEditSell = (row) => {
  sellData.form = JSON.parse(JSON.stringify(row))
  sellData.formVisible = true
}

// 保存售出订单（新增/编辑）
const saveSell = () => {
  sellFormRef.value.validate((valid) => {
    if (valid) {
      if (sellData.form.id) {
        // 编辑：调用sell表更新接口
        request.put('/sells/update', sellData.form).then(res => {
          if (res.code === '200') {
            ElMessage.success('编辑售出订单成功')
            sellData.formVisible = false
            loadSellOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      } else {
        // 新增：调用sell表新增接口
        request.post('/sells/add', sellData.form).then(res => {
          if (res.code === '200') {
            ElMessage.success('新增售出订单成功')
            sellData.formVisible = false
            loadSellOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      }
    }
  })
}

// 删除售出订单
const deleteSell = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', { type: 'warning' })
      .then(() => {
        request.delete(`/sells/deleteById/${id}`).then(res => {
          if (res.code === '200') {
            ElMessage.success('删除售出订单成功')
            loadSellOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      })
      .catch(() => {})
}

// 售出订单分页切换
const changeSellPage = (pageNum) => {
  sellData.pageNum = pageNum
  loadSellOrders()
}

// 重置售出订单查询条件
const resetSell = () => {
  sellData.orderNo = null
  sellData.pageNum = 1
  loadSellOrders()
}



// ========== 进货订单（purchase表）相关数据 & 方法 ==========
const purchaseData = reactive({
  formVisible: false, // 弹窗显隐
  form: {}, // 表单数据
  tableData: [], // 表格数据
  pageNum: 1, // 页码
  pageSize: 7, // 页大小
  total: 0, // 总条数
  orderNo: null, // 查询条件：订单编号
  supplierData: [], // 供货商列表
  goodsList: []
})

// 进货订单表单校验规则
const purchaseRules = reactive({
  goodsId: [ // 修正：从name改为goodsId（和下拉框prop="goodsId"匹配）
    { required: true, message: '请选择商品', trigger: 'blur' }
  ],
  count: [{ required: true, message: '请输入进货数量', trigger: 'blur' }],
  total: [{ required: true, message: '请输入订单总价', trigger: 'blur' }],
  orderNo: [{ required: true, message: '请输入订单编号', trigger: 'blur' }],
  supplierId: [{ required: true, message: '请选择供货商', trigger: 'blur' }],
  time: [{ required: true, message: '请选择进货时间', trigger: 'blur' }]
})

const purchaseFormRef = ref()

// 加载进货订单列表
const loadPurchaseOrders = () => {
  request.get('/purchase/selectPage', {
    params: {
      pageNum: purchaseData.pageNum,
      pageSize: purchaseData.pageSize,
      orderNo: purchaseData.orderNo
    }
  }).then(res => {
    if (res.code === '200') {
      purchaseData.tableData = res.data?.list || []
      purchaseData.total = res.data?.total
    }
  })
}

// 加载供货商列表（进货订单专用）
const loadSupplier = () => {
  console.log("开始调用供货商接口"); // 日志1：确认方法执行
  request.get('/supplier/selectName')
      .then(res => {
        console.log("供货商接口返回数据：", res); // 日志2：看后端返回内容
        if (res.code === '200') {
          purchaseData.supplierData = res.data;
          console.log("赋值后的供货商列表：", purchaseData.supplierData); // 日志3：看是否有数据
        } else {
          ElMessage.error(res.msg)
        }
      })
      .catch(err => {
        console.error("供货商接口请求失败：", err); // 日志4：捕获请求错误
      })
}

// 加载商品列表（进货订单专用：赋值到purchaseData.goodsList）
const loadPurchaseGoods = () => {
  console.log("【进货订单】开始调用商品列表接口"); // 调试日志：确认方法执行
  request.get('/goods/selectName')
      .then(res => {
        console.log("【进货订单】商品接口返回数据：", res); // 调试日志：看接口返回内容
        if (res.code === '200') {
          purchaseData.goodsList = res.data; // 赋值到进货的goodsList（关键！）
          console.log("【进货订单】赋值后的goodsList：", purchaseData.goodsList); // 确认赋值成功
        } else {
          console.log("【进货订单】商品接口返回code异常：", res.code);
          ElMessage.error("进货订单加载商品列表失败：" + res.msg);
        }
      })
      .catch(err => {
        console.error("【进货订单】商品接口请求失败：", err); // 调试日志：看请求错误
        ElMessage.error("进货订单加载商品列表失败：网络/接口异常");
      });
}

// 新增进货订单
const handleAddPurchase = () => {
  purchaseData.form = {}
  purchaseData.formVisible = true
}

// 编辑进货订单
const handleEditPurchase = (row) => {
  purchaseData.form = JSON.parse(JSON.stringify(row))
  purchaseData.formVisible = true
}

// 保存进货订单（新增/编辑）
const savePurchase = () => {
  purchaseFormRef.value.validate((valid) => {
    if (valid) {
      if (purchaseData.form.id) {
        // 编辑：调用purchase表更新接口
        request.put('/purchase/update', purchaseData.form).then(res => {
          if (res.code === '200') {
            ElMessage.success('编辑进货订单成功')
            purchaseData.formVisible = false
            loadPurchaseOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      } else {
        // 新增：调用purchase表新增接口
        request.post('/purchase/add', purchaseData.form).then(res => {
          if (res.code === '200') {
            ElMessage.success('新增进货订单成功')
            purchaseData.formVisible = false
            loadPurchaseOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      }
    }
  })
}

// 删除进货订单
const deletePurchase = (id) => {
  ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？', '删除确认', { type: 'warning' })
      .then(() => {
        request.delete(`/purchase/deleteById/${id}`).then(res => {
          if (res.code === '200') {
            ElMessage.success('删除进货订单成功')
            loadPurchaseOrders()
          } else {
            ElMessage.error(res.msg)
          }
        })
      })
      .catch(() => {})
}

// 进货订单分页切换
const changePurchasePage = (pageNum) => {
  purchaseData.pageNum = pageNum
  loadPurchaseOrders()
}

// 重置进货订单查询条件
const resetPurchase = () => {
  purchaseData.orderNo = null
  purchaseData.pageNum = 1
  loadPurchaseOrders()
}

// ========== 初始化加载 ==========
loadGoods()
loadSellOrders() // 初始化加载售出订单
loadPurchaseOrders() // 初始化加载进货订单
loadSupplier() // 初始化加载供货商列表
loadPurchaseGoods()
</script>

<style scoped>
.card {
  background: #fff;
  padding: 15px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.dialog-footer {
  text-align: right;
}
</style>