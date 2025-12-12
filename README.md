# 电商B2B2C系统 - 区块链溯源与跨境电商模块

## 功能概述

本项目实现了两个主要功能模块：

1. **区块链技术的商品溯源系统**：记录商品生产、运输、存储、销售等全流程信息，用户可通过扫码查看溯源数据。

2. **支持多国语言及多货币结算的跨境电商模块**：自动处理汇率转换及国际物流信息对接。

## 技术架构

系统采用Spring + Hibernate架构，遵循分层设计原则：

- **实体层**：定义区块链溯源记录、跨境订单、汇率等实体类
- **DAO层**：数据访问对象，封装数据访问操作
- **服务层**：业务逻辑处理，提供对外服务接口
- **控制器层**：处理HTTP请求，提供API接口

## 主要模块说明

### 1. 区块链溯源模块

#### 实体类：BlockchainTrace
- 包含商品ID、溯源ID、区块哈希、交易哈希、溯源环节、描述、操作员、时间、位置、设备等字段
- 用于记录商品从生产到销售的全流程信息

#### DAO接口：BlockchainTraceDAO
- 提供按商品ID、溯源ID、区块哈希、交易哈希查询溯源记录的方法

#### 服务接口：IBlockchainTraceService
- 提供保存、更新、删除溯源记录的方法
- 提供按商品ID、溯源ID、区块哈希、交易哈希查询溯源记录的方法
- 提供生成溯源二维码、验证溯源记录真实性的方法
- 提供记录生产、运输、存储、销售环节信息的方法

#### 控制器：BlockchainTraceServlet
- 提供查询溯源信息、验证溯源记录、生成二维码、记录各环节信息的API接口

### 2. 跨境电商模块

#### 实体类：CrossBorderOrder
- 包含订单ID、报关单编号、审核状态、清关状态、货币代码、汇率、国际物流单号、物流公司、目的国、目的地址、收货人、收货人电话等字段
- 用于记录跨境订单的详细信息

#### 实体类：CurrencyExchangeRate
- 包含源货币、目标货币、汇率、生效日期、失效日期、数据来源、状态等字段
- 用于存储不同货币之间的汇率信息

#### DAO接口：CrossBorderOrderDAO
- 提供按订单ID、报关单编号、审核状态、清关状态查询跨境订单的方法

#### DAO接口：CurrencyExchangeRateDAO
- 提供查询汇率信息的方法

#### 服务接口：ICrossBorderOrderService
- 提供保存、更新、删除跨境订单的方法
- 提供按订单ID、报关单编号、审核状态、清关状态查询跨境订单的方法
- 提供审核订单、更新清关状态、更新报关信息、生成报关单的方法
- 提供货币转换、更新国际物流信息的方法

#### 控制器：CrossBorderOrderServlet
- 提供查询跨境订单、审核订单、更新清关状态、更新物流信息、货币转换、生成报关单的API接口

## 使用方法

### 区块链溯源模块

1. 记录生产信息：
```java
blockchainTraceService.recordProductionInfo(1L, "商品生产完成，生产日期：2023-07-01", "工厂管理员");
```

2. 记录运输信息：
```java
blockchainTraceService.recordTransportInfo(1L, "商品从工厂运输到仓库", "运输公司", "中国上海");
```

3. 记录存储信息：
```java
blockchainTraceService.recordStorageInfo(1L, "商品存储在仓库", "仓库管理员", "中国上海");
```

4. 记录销售信息：
```java
blockchainTraceService.recordSalesInfo(1L, "商品销售给消费者", "电商平台");
```

5. 查询商品溯源信息：
```java
List<BlockchainTrace> traces = blockchainTraceService.queryTraceByGoodsId(1L);
```

6. 生成溯源二维码：
```java
String qrCode = blockchainTraceService.generateTraceQRCode(1L);
```

### 跨境电商模块

1. 创建跨境订单：
```java
CrossBorderOrder order = new CrossBorderOrder();
order.setOrderId("ORDER-20230701-001");
order.setCurrencyCode("USD");
order.setDestinationCountry("美国");
order.setDestinationAddress("纽约市曼哈顿区");
order.setConsignee("John Doe");
order.setConsigneePhone("1234567890");
crossBorderOrderService.saveCrossBorderOrder(order);
```

2. 审核跨境订单：
```java
crossBorderOrderService.auditCrossBorderOrder("ORDER-20230701-001", "Approved");
```

3. 更新清关状态：
```java
crossBorderOrderService.updateCustomsClearanceStatus("ORDER-20230701-001", "Completed");
```

4. 更新国际物流信息：
```java
crossBorderOrderService.updateInternationalLogistics("ORDER-20230701-001", "123456789", "DHL");
```

5. 货币转换：
```java
BigDecimal amount = new BigDecimal(100);
BigDecimal convertedAmount = crossBorderOrderService.convertCurrency(amount, "USD", "CNY");
```

## API接口

### 区块链溯源模块接口

- 查询溯源信息：GET /trace/{goodsId}
- 验证溯源记录：GET /trace/verify/{traceId}
- 生成二维码：GET /trace/qr/{goodsId}
- 记录生产信息：POST /trace/record/production
- 记录运输信息：POST /trace/record/transport
- 记录存储信息：POST /trace/record/storage
- 记录销售信息：POST /trace/record/sales

### 跨境电商模块接口

- 查询跨境订单：GET /cross-border/order/{orderId}
- 审核订单：POST /cross-border/order/audit/{orderId}
- 更新清关状态：POST /cross-border/order/clearance/{orderId}
- 更新物流信息：POST /cross-border/order/logistics/{orderId}
- 货币转换：GET /cross-border/currency/convert
- 生成报关单：POST /cross-border/order/declaration/{orderId}
- 更新报关信息：POST /cross-border/order/declaration/update/{orderId}

## 测试

可以使用提供的BlockchainTest类进行功能测试，验证区块链溯源和跨境电商模块的功能是否正常。

## 注意事项

1. 需要在applicationContext.xml中配置数据源和Hibernate相关配置
2. 需要创建相应的数据库表结构
3. 区块链功能需要集成区块链节点，实际使用时需要配置区块链相关参数
4. 汇率信息需要定期更新，确保汇率数据的准确性
5. 国际物流对接需要集成第三方物流API，实际使用时需要配置物流接口参数
