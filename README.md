# supermarket-management
超市管理系统（Vue + Spring Boot）

# 超市管理系统

## 遇到的困难

### 1.前后端的参数

在实现删除功能时失败，发现是前端传参方式和后端接参方式不兼容的问题：前端是把id拼在URL路径中，('/admin/deleteById/' + id)

### 前端传参的两种方式

* 路径参数 如('/admin/deleteById/' + id)
* 请求参数 如('/admin/deleteById',{params:{id:id}}) 像备注栏一样

### 后端接参的两种方式

* PathVariable **从URL路径中提取参数**，和路径参数配套
* RequestParam **从URL的“备注栏”提取参数**，和请求参数配套

**PathVariable搭配 @DeleteMapping("/deleteById/{id}")中的{id}是路径参数占位符**

RequestParam搭配@DeleteMapping("/deleteById")

### 2.如何实现图片上传：

* 前端实现：el-upload组件中，action="'http://localhost:9090/files/upload'"  指定图片上传的后端接口地址，图片上传成功后，on-success="handleFileUpload"来调用回调函数将URL赋值给data中form的img字段

* 后端实现：有图片上传接口("/upload")（将图片传到后端）和图片下载接口("/download")（将图片展示在前端）

### 3.下拉框的实现

1）.前端的loadGoods方法调用后端接口/goods/selectName，获取所有商品的id和name，通过语句sellData.goodsList = res.data将数据存入，比如得到数据如[  {"id": 15, "name": "光明原味酸奶"},  {"id": 16, "name": "伊利纯牛奶250ml"},  ... ]

2）.`el-select + el-option`实现渲染，重点：

- `:label="item.name"`：决定下拉框**显示什么**（比如 “光明原味酸奶”）；
- `:value="item.id"`：决定选中后**实际存储什么**（比如 15）
- `v-model="sellData.form.goodsId"`：把选中的`item.id`绑定到表单的`goodsId`字段

3）.数据提交：前端把`sellData.form`（包含`goodsId:15`、`count:10`等）传给后端，后端接收的`Sells`对象中，`goodsId`=15（非空），满足业务要求。

### 4.前端不显示商品名称

因为Sells实体类中没有定义name，然后Mapper层也没有和goods联表查询。

sql语句为：

`select sells.*,goods.name AS name`

`FROM sells` 

`LEFT JOIN goods ON sells.good_id=goods.id`

`order by sells.id DESC`

### 5.更改密码功能的实现

用Post接口而不是一般更新时用的Put，原因：Put适用于普通数据的更新操作，可以理解成把数据整体进行更新，而修改密码是执行一次安全敏感操作，并且修改密码往往伴随着两次密码一致校验，清除登录状态等操作

------

# Tips

1.在vue中写save功能时，因为add和edit都会调用save，在save中加一条判断，若不存在id则实现编辑功能，若存在id则是添加功能

2/模糊查询要加通配符，@Select("select * from category where name like concat('%', #{name}, '%')") List<Category> selectAll(Category category);

3.在xml中写动态sql时，要加上**mapper-locations: classpath:mapper/*.xml**

4.实现图片上传功能

5.用包装类Integer接受可能为空的参数，可以进行条件判断（是否为null），Int是基本类型，Integer是包装类。

6.查询类接口用GET（无请求体），新增用POST，修改用PUT，@RequestBody仅用于接收JSON请求体

7.在Service方法用@Transactional注解确保事务一致性，确保“库存扣减和订单新增”要么都成功要么都回滚（TODO）

8.找了好久才发现的错误。。。在@Select注解中SQL字符串拼接时没有加空格导致生成的sql语法错误。。

![image-20251213212727491](C:\Users\XYR\AppData\Roaming\Typora\typora-user-images\image-20251213212727491.png)

9.关联表只存外键ID，通过LEFT  JOIN关联查询，不存关联表的名称字段。避免数据冗余。





