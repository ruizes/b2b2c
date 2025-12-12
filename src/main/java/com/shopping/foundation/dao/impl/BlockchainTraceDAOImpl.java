package com.shopping.foundation.dao.impl;

import com.shopping.core.base.GenericDAO;
import com.shopping.foundation.dao.BlockchainTraceDAO;
import com.shopping.foundation.domain.BlockchainTrace;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BlockchainTraceDAOImpl extends GenericDAO<BlockchainTrace> implements BlockchainTraceDAO {
    @Override
    public List<BlockchainTrace> queryByGoodsId(Long goodsId) {
        String hql = "from BlockchainTrace where goodsId = :goodsId order by addTime desc";
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        return find(hql, params, 0, -1);
    }
    
    @Override
    public BlockchainTrace queryByTraceId(String traceId) {
        String hql = "from BlockchainTrace where traceId = :traceId";
        Map<String, Object> params = new HashMap<>();
        params.put("traceId", traceId);
        List<BlockchainTrace> traces = find(hql, params, 0, 1);
        return traces != null && !traces.isEmpty() ? traces.get(0) : null;
    }
    
    @Override
    public BlockchainTrace queryByBlockHash(String blockHash) {
        String hql = "from BlockchainTrace where blockHash = :blockHash";
        Map<String, Object> params = new HashMap<>();
        params.put("blockHash", blockHash);
        List<BlockchainTrace> traces = find(hql, params, 0, 1);
        return traces != null && !traces.isEmpty() ? traces.get(0) : null;
    }
    
    @Override
    public BlockchainTrace queryByTransactionHash(String transactionHash) {
        String hql = "from BlockchainTrace where transactionHash = :transactionHash";
        Map<String, Object> params = new HashMap<>();
        params.put("transactionHash", transactionHash);
        List<BlockchainTrace> traces = find(hql, params, 0, 1);
        return traces != null && !traces.isEmpty() ? traces.get(0) : null;
    }
}
