package com.shopping.foundation.service;

import java.util.List;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.domain.BlockchainTrace;

public interface IBlockchainTraceService {
    // 保存溯源记录
    boolean save(BlockchainTrace trace);
    
    // 更新溯源记录
    boolean update(BlockchainTrace trace);
    
    // 删除溯源记录
    boolean delete(Long id);
    
    // 查询溯源记录
    BlockchainTrace getObjById(Long id);
    
    // 分页查询
    IPageList list(IQueryObject properties);
    
    // 根据商品ID查询溯源记录
    List<BlockchainTrace> queryByGoodsId(Long goodsId);
    
    // 根据溯源ID查询记录
    BlockchainTrace queryByTraceId(String traceId);
    
    // 生成溯源二维码
    String generateTraceQRCode(String traceId);
    
    // 验证溯源记录的真实性
    boolean verifyTrace(String traceId);
    
    // 生产环节记录
    boolean recordProduction(Long goodsId, String content, String operator, String location);
    
    // 运输环节记录
    boolean recordTransport(Long goodsId, String content, String operator, String location);
    
    // 质检环节记录
    boolean recordInspection(Long goodsId, String content, String operator, String location);
    
    // 销售环节记录
    boolean recordSale(Long goodsId, String content, String operator, String location);
}
