# B2B2C电商系统 - 区块链溯源与跨境电商模块

## 项目概述

本项目是一个B2B2C电商系统的扩展，集成了区块链商品溯源系统和跨境电商模块，为用户提供商品全流程溯源和多国语言、多货币结算的跨境购物体验。

## 功能模块

### 1. 区块链商品溯源系统

#### 功能特点
- 记录商品生产、运输、质检、销售等全流程信息
- 支持扫码查看溯源数据
- 验证溯源记录的真实性
- 生成溯源二维码

#### 核心实体
- **BlockchainTrace**: 溯源记录实体，包含trace_id、区块哈希、交易哈希、记录类型、记录内容等字段

#### 核心服务
- **IBlockchainTraceService**: 溯源系统服务接口，包含记录生产、运输、质检、销售环节，生成二维码，验证记录等方法
- **BlockchainTraceServiceImpl**: 服务实现类，实现所有溯源业务逻辑

#### 控制器
- **BlockchainTraceController**: 处理溯源查询、验证、记录等前端请求

### 2. 跨境电商模块

#### 功能特点
- 支持多国语言和多货币结算
- 自动处理汇率转换
- 国际物流信息对接
- 报关和清关状态管理

#### 核心实体
- **CurrencyExchangeRate**: 货币汇率实体，包含源货币、目标货币、汇率、生效时间等字段
- **InternationalLogistics**: 国际物流实体，包含物流单号、订单信息、物流公司、物流状态等字段
- **CrossBorderOrder**: 跨境订单实体，包含订单币种、汇率、关税、报关信息等字段

#### 核心服务
- **ICurrencyExchangeRateService**: 货币汇率服务，包含汇率查询、货币转换、批量更新等方法
- **IInternationalLogisticsService**: 国际物流服务，包含物流信息查询、状态更新、轨迹获取等方法
- **ICrossBorderOrderService**: 跨境订单服务，包含订单审核、报关单生成、清关状态更新等方法

#### 控制器
- **CurrencyExchangeRateController**: 处理汇率查询和转换请求
- **InternationalLogisticsController**: 处理物流信息查询和更新请求
- **CrossBorderOrderController**: 处理跨境订单管理请求

## 页面设计

### 区块链溯源页面
- 文件: `blockchain_trace.html`
- 功能: 提供商品溯源查询界面，支持输入溯源ID查询商品全流程信息

### 跨境订单管理页面
- 文件: `cross_border_order.html`
- 功能: 提供跨境订单管理界面，支持订单审核、报关单生成等操作

## 技术栈

- **后端**: Java + Spring + Hibernate
- **前端**: HTML + CSS + JavaScript
- **数据库**: MySQL
- **区块链**: 集成区块链技术实现商品溯源

## 项目结构

```
├── src/main/java/com/shopping/foundation/
│   ├── domain/            # 实体类
│   │   ├── BlockchainTrace.java
│   │   ├── CurrencyExchangeRate.java
│   │   ├── InternationalLogistics.java
│   │   └── CrossBorderOrder.java
│   ├── dao/               # 数据访问层
│   │   ├── BlockchainTraceDAO.java
│   │   ├── CurrencyExchangeRateDAO.java
│   │   ├── InternationalLogisticsDAO.java
│   │   └── CrossBorderOrderDAO.java
│   ├── service/           # 服务层接口
│   │   ├── IBlockchainTraceService.java
│   │   ├── ICurrencyExchangeRateService.java
│   │   ├── IInternationalLogisticsService.java
│   │   └── ICrossBorderOrderService.java
│   ├── service/impl/      # 服务实现类
│   │   ├── BlockchainTraceServiceImpl.java
│   │   ├── CurrencyExchangeRateServiceImpl.java
│   │   ├── InternationalLogisticsServiceImpl.java
│   │   └── CrossBorderOrderServiceImpl.java
│   └── servlet/           # 控制器
│       ├── BlockchainTraceController.java
│       ├── CurrencyExchangeRateController.java
│       ├── InternationalLogisticsController.java
│       └── CrossBorderOrderController.java
├── src/main/webapp/WEB-INF/templates/
│   ├── blockchain_trace.html
│   └── cross_border_order.html
└── README.md
```

## 使用说明

### 区块链溯源系统
1. 记录商品生产、运输、质检、销售环节信息
2. 生成溯源二维码
3. 用户扫码输入溯源ID查看商品全流程信息
4. 验证溯源记录的真实性

### 跨境电商模块
1. 设置货币汇率
2. 创建跨境订单
3. 审核订单
4. 生成报关单
5. 查询物流信息和状态
6. 更新清关状态

## 未来扩展

- 集成更多区块链平台
- 支持更多货币和语言
- 优化物流跟踪功能
- 增加智能清关算法
