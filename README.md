# secondhand-trade 校园二手交易平台

基于 Spring Boot 3 + MyBatis-Plus + Redis + Spring Security + JWT 的二手交易平台后端骨架。

## 模块划分

| 包 | 负责人 | 职责 |
| --- | --- | --- |
| common | 公共 | Redis/MyBatis-Plus 配置、全局异常、统一返回结果 R、RedisUtil、JwtUtil |
| user | A同学 | 用户、权限、个人中心 |
| goods | B同学 | 商品、分类 |
| search | C同学 | ES 检索 |
| trade | D同学 | 订单、收藏 | 

## 开发任务明细（每人只动自己包下的 ServiceImpl）

> 红线：`com.secondhand.common` 四人共用，谁都不要私改，需要加东西组内商量。

### A同学 — `com.secondhand.user`（用户、权限） 

文件：`user/service/impl/UserServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `login(LoginDTO)` | 用户登录：用 AuthenticationManager 校验账号密码，通过后返回 JWT；失败抛异常 |
| `register(RegisterDTO)` | 用户注册：查 username 唯一 → 密码 BCrypt 加密 → 默认 role=user/status=1 → 插入 t_user |
| `updateUser(UpdateUserDTO)` | 修改资料：从 SecurityContext 取当前用户，只更新 nickname、phone（不允许改 username/role） |
| `updatePwd(UpdatePwdDTO)` | 修改密码：比对旧密码 → 加密新密码入库 |
| `getById(Long id)` | 查用户详情：按 id 查 t_user，组装 UserVO 返回（不要返回 password） |

另需自建：`user/controller/CaptchaController.java`（生成 6 位验证码存 Redis，key 如 captcha:手机号，登录时校验）。

### B同学 — `com.secondhand.goods`（商品、分类）

文件1：`goods/service/impl/GoodsServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `saveGoods(GoodsSaveDTO)` | 发布商品：取当前登录用户 ID → 默认 status=1 上架 → 插入 t_goods → 写 Redis 缓存 goods:{id} |
| `updateGoods(GoodsUpdateDTO)` | 编辑/下架：校验是否本人发布 → 更新字段，status=0 即下架 → 刷新 Redis 缓存 |
| `getById(Long id)` | 查商品详情：先查 Redis，没有再查 t_goods，组装 GoodsVO |

文件2：`goods/service/impl/CategoryServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `saveCategory(CategoryDTO)` | 新增分类：插入 t_category，默认 status=1 |
| `updateCategory(CategoryDTO)` | 修改分类：按 id 更新 name 或 status（status=0 停用） |
| `listAll()` | 查所有启用分类：查 status=1 的 t_category，组装 List<CategoryVO> 给前端下拉 |

### C同学 — `com.secondhand.search`（ES 检索，工作量最大）

文件：`search/service/impl/SearchServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `searchGoods(SearchGoodsDTO)` | 关键词搜索：title 分词匹配 keyword → 按 minPrice/maxPrice 价格区间过滤 → 分页 pageNum/pageSize → title 高亮 `<em>关键词</em>` → 封装 List<SearchGoodsVO> |

另需自建（骨架没有，要自己搭）：
- `search/doc/GoodsDoc.java`：ES 文档实体（@Document(indexName="goods")，字段 id/title/description/price/categoryId）
- `search/repository/GoodsRepository.java`：ES 仓库接口
- 数据同步：把 t_goods 增删改同步到 ES 索引

### D同学 — `com.secondhand.trade`（订单、收藏）

文件1：`trade/service/impl/OrderServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `createOrder(OrderCreateDTO)` | 创建订单（核心）：取当前用户 ID → Redis 分布式锁 lock:order:{goodsId} 防重复下单 → 跨包调 GoodsMapper 校验商品上架 → 插入 t_order，orderStatus=WAIT_PAY → 释放锁 |
| `updateStatus(OrderStatusDTO)` | 更新订单状态：按 orderId 改 orderStatus（WAIT_PAY→FINISH/CANCEL），校验流转合法 |
| `getById(Long id)` | 查订单详情：按 id 查 t_order，组装 OrderVO |

文件2：`trade/service/impl/CollectServiceImpl.java`

| 方法 | 功能 |
| --- | --- |
| `addCollect(CollectDTO)` | 收藏商品：取当前用户 ID → 插入 t_collect（靠 uk_user_goods 唯一键防重复） |
| `cancelCollect(Long id)` | 取消收藏：按收藏 id 删除 t_collect 记录（校验本人） |

> D 可跨包引用 `com.secondhand.goods.mapper.GoodsMapper` 查商品状态（只引用 Mapper，不改 B 的代码）。

### 开发完成自检

| 成员 | 测什么 | 预期 |
| --- | --- | --- |
| A | POST /user/login 对错密码 | 对→返回 token；错→报错 |
| B | POST /goods 发布后 GET /goods/{id} | 能查到，Redis 有缓存 |
| C | GET /search/goods?keyword=书 | 返回带高亮的列表 |
| D | POST /order 下单后查订单 | WAIT_PAY，重复下单被锁拦截 |

## 技术栈

- JDK 17 + Spring Boot 3.0.5
- MyBatis-Plus 3.5.3.1 + MySQL
- Spring Data Redis
- Spring Security + JJWT 0.11.5

## 快速开始

1. 执行 `init.sql` 初始化数据库
2. 修改 `application-dev.yml` 中的数据库、Redis 连接信息
3. 启动 `SecondhandTradeApplication`