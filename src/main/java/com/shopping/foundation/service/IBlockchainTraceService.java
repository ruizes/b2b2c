package com.shopping.foundation.service;

import com.shopping.foundation.domain.BlockchainTrace;
import java.util.List;

public interface IBlockchainTraceService {
    void saveTrace(BlockchainTrace trace);
    void updateTrace(BlockchainTrace trace);
    void deleteTrace(Long id);
    BlockchainTrace getTrace(Long id);
    List<BlockchainTrace> queryTraceByGoodsId(Long goodsId);
    BlockchainTrace queryTraceByTraceId(String traceId);
    BlockchainTrace queryTraceByBlockHash(String blockHash);
    BlockchainTrace queryTraceByTransactionHash(String transactionHash);
    String generateTraceQRCode(Long goodsId);
    boolean verifyTraceAuthenticity(String traceId);
    void recordProductionInfo(Long goodsId, String description, String operator);
    void recordTransportInfo(Long goodsId, String description, String operator, String location);
    void recordStorageInfo(Long goodsId, String description, String operator, String location);
    void recordSalesInfo(Long goodsId, String description, String operator);
}
