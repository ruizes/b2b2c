package com.shopping.foundation.test;

import com.shopping.foundation.domain.BlockchainTrace;
import com.shopping.foundation.domain.CrossBorderOrder;
import com.shopping.foundation.service.IBlockchainTraceService;
import com.shopping.foundation.service.ICrossBorderOrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.math.BigDecimal;
import java.util.List;

public class BlockchainTest {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // 测试区块链溯源功能
        IBlockchainTraceService traceService = (IBlockchainTraceService) context.getBean("blockchainTraceServiceImpl");
        
        // 记录生产信息
        traceService.recordProductionInfo(1L, "商品生产完成，生产日期：2023-07-01", "工厂管理员");
        
        // 记录运输信息
        traceService.recordTransportInfo(1L, "商品从工厂运输到仓库", "运输公司", "中国上海");
        
        // 记录存储信息
        traceService.recordStorageInfo(1L, "商品存储在仓库", "仓库管理员", "中国上海");
        
        // 记录销售信息
        traceService.recordSalesInfo(1L, "商品销售给消费者", "电商平台");
        
        // 查询商品溯源信息
        List<BlockchainTrace> traces = traceService.queryTraceByGoodsId(1L);
        System.out.println("商品溯源信息：");
        for (BlockchainTrace trace : traces) {
            System.out.println("环节：" + trace.getTraceStep() + "，描述：" + trace.getDescription() + "，时间：" + trace.getTraceTime());
        }
        
        // 测试跨境电商功能
        ICrossBorderOrderService crossBorderOrderService = (ICrossBorderOrderService) context.getBean("crossBorderOrderServiceImpl");
        
        // 创建跨境订单
        CrossBorderOrder order = new CrossBorderOrder();
        order.setOrderId("ORDER-20230701-001");
        order.setCurrencyCode("USD");
        order.setDestinationCountry("美国");
        order.setDestinationAddress("纽约市曼哈顿区");
        order.setConsignee("John Doe");
        order.setConsigneePhone("1234567890");
        crossBorderOrderService.saveCrossBorderOrder(order);
        
        // 查询跨境订单
        CrossBorderOrder savedOrder = crossBorderOrderService.queryCrossBorderOrderByOrderId("ORDER-20230701-001");
        System.out.println("跨境订单信息：");
        System.out.println("订单ID：" + savedOrder.getOrderId() + "，货币：" + savedOrder.getCurrencyCode() + "，目的地：" + savedOrder.getDestinationCountry());
        
        // 货币转换
        BigDecimal amount = new BigDecimal(100);
        BigDecimal convertedAmount = crossBorderOrderService.convertCurrency(amount, "USD", "CNY");
        System.out.println("100 USD 转换为 CNY：" + convertedAmount);
    }
}
