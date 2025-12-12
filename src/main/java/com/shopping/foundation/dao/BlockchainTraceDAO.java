package com.shopping.foundation.dao;

import java.util.List;
import com.shopping.core.dao.IEntityDAO;
import com.shopping.foundation.domain.BlockchainTrace;

public interface BlockchainTraceDAO extends IEntityDAO<BlockchainTrace> {
    // 根据商品ID查询溯源记录
    List<BlockchainTrace> queryByGoodsId(Long goodsId);
    
    // 根据溯源ID查询记录
    BlockchainTrace queryByTraceId(String traceId);
    
    // 根据区块哈希查询记录
    BlockchainTrace queryByBlockHash(String blockHash);
    
    // 根据交易哈希查询记录
    BlockchainTrace queryByTransactionHash(String transactionHash);
}
