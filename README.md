# 基于 Spring Boot 状态机的订单流转系统

## 📖 项目简介

本项目实现了一个基于 **Spring Boot + Spring Statemachine** 的订单状态流转系统。
通过状态机来管理订单的生命周期，避免了复杂的 `if-else` 或 `switch` 判断，使订单流转逻辑更加清晰、可维护和可扩展。

适用于电商平台、支付平台、业务审批等存在**状态驱动**场景的系统。

---

## ⚙️ 技术栈

* **Spring Boot**: 项目基础框架
* **Spring Statemachine**: 状态机框架，用于定义状态、事件和流转规则
* **Lombok**: 简化 Java POJO 编写
* **H2/MySQL**: 持久化存储订单数据（可选）
* **Maven/Gradle**: 项目构建工具

---

## 🚀 功能特性

* 使用状态机驱动订单流转，支持可视化状态管理
* 支持订单状态事件触发（如下单、支付、发货、收货、取消）
* 提供 RESTful API 进行订单操作
* 具备状态持久化能力，可防止服务重启导致状态丢失

---

## 🔄 订单流转流程

### 状态枚举

* **WAIT\_PAYMENT**: 待付款
* **WAIT\_DELIVER**: 待发货
* **WAIT\_RECEIVE**: 待收货
* **FINISH**: 已完成
* **CANCEL**: 已取消

### 事件枚举

* **PAYED**: 支付
* **DELIVER**: 发货
* **RECEIVE**: 收货
* **CANCEL**: 取消

### 状态转换关系

```mermaid
stateDiagram-v2
    [*] --> WAIT_PAYMENT
    WAIT_PAYMENT --> WAIT_DELIVER: PAYED
    WAIT_DELIVER --> WAIT_RECEIVE: DELIVER
    WAIT_RECEIVE --> FINISH: RECEIVE
    WAIT_PAYMENT --> CANCEL: CANCEL
    WAIT_DELIVER --> CANCEL: CANCEL
```

---

## 📦 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/yourname/order-statemachine-demo.git
cd order-statemachine-demo
```

### 2. 启动应用

```bash
mvn spring-boot:run
```

### 3. 示例 API

* 创建订单

  ```bash
  POST /orders/create
  ```
* 支付订单

  ```bash
  POST /orders/{id}/pay
  ```
* 发货订单

  ```bash
  POST /orders/{id}/deliver
  ```
* 确认收货

  ```bash
  POST /orders/{id}/receive
  ```
* 取消订单

  ```bash
  POST /orders/{id}/cancel
  ```

---

## 🛠️ 项目结构

```
src
 └── main
     ├── java
     │   └── com.example.statemachine
     │        ├── config        # 状态机配置
     │        ├── controller    # REST API 控制器
     │        ├── entity        # 订单实体
     │        ├── service       # 订单服务
     │        └── statemachine  # 状态机定义
     └── resources
         └── application.yml
```

---

## 📌 TODO

* [ ] 接入数据库持久化订单状态
* [ ] 提供可视化状态流转图
* [ ] 增加单元测试与集成测试

---

## 📜 License

本项目基于 MIT License 开源，欢迎自由使用与二次开发。
