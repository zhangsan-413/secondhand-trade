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

## 技术栈

- JDK 17 + Spring Boot 3.0.5
- MyBatis-Plus 3.5.3.1 + MySQL
- Spring Data Redis
- Spring Security + JJWT 0.11.5

## 快速开始

1. 执行 `init.sql` 初始化数据库
2. 修改 `application-dev.yml` 中的数据库、Redis 连接信息
3. 启动 `SecondhandTradeApplication`