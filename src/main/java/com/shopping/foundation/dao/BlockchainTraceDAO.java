package com.shopping.foundation.dao;

import com.shopping.core.dao.IGenericDAO;
import com.shopping.foundation.domain.BlockchainTrace;
import java.util.List;

public interface BlockchainTraceDAO extends IGenericDAO<BlockchainTrace> {
    List<BlockchainTrace> queryByGoodsId(Long goodsId);
    BlockchainTrace queryByTraceId(String traceId);
    BlockchainTrace queryByBlockHash(String blockHash);
    BlockchainTrace queryByTransactionHash(String transactionHash);
}
