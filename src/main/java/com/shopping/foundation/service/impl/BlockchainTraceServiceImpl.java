package com.shopping.foundation.service.impl;

import com.shopping.core.tools.QRCodeEncoderHandler;
import com.shopping.foundation.dao.BlockchainTraceDAO;
import com.shopping.foundation.domain.BlockchainTrace;
import com.shopping.foundation.service.IBlockchainTraceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class BlockchainTraceServiceImpl implements IBlockchainTraceService {
    @Autowired
    private BlockchainTraceDAO blockchainTraceDAO;
    
    @Override
    public void saveTrace(BlockchainTrace trace) {
        if (trace.getTraceId() == null || trace.getTraceId().isEmpty()) {
            trace.setTraceId(UUID.randomUUID().toString());
        }
        trace.setAddTime(new Date());
        trace.setTraceTime(new Date());
        blockchainTraceDAO.save(trace);
    }
    
    @Override
    public void updateTrace(BlockchainTrace trace) {
        blockchainTraceDAO.update(trace);
    }
    
    @Override
    public void deleteTrace(Long id) {
        blockchainTraceDAO.remove(id);
    }
    
    @Override
    public BlockchainTrace getTrace(Long id) {
        return blockchainTraceDAO.get(id);
    }
    
    @Override
    public List<BlockchainTrace> queryTraceByGoodsId(Long goodsId) {
        return blockchainTraceDAO.queryByGoodsId(goodsId);
    }
    
    @Override
    public BlockchainTrace queryTraceByTraceId(String traceId) {
        return blockchainTraceDAO.queryByTraceId(traceId);
    }
    
    @Override
    public BlockchainTrace queryTraceByBlockHash(String blockHash) {
        return blockchainTraceDAO.queryByBlockHash(blockHash);
    }
    
    @Override
    public BlockchainTrace queryTraceByTransactionHash(String transactionHash) {
        return blockchainTraceDAO.queryByTransactionHash(transactionHash);
    }
    
    @Override
    public String generateTraceQRCode(Long goodsId) {
        String traceUrl = "https://your-domain.com/trace?goodsId=" + goodsId;
        try {
            return QRCodeEncoderHandler.encodeQRCode(traceUrl, 300, 300);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean verifyTraceAuthenticity(String traceId) {
        BlockchainTrace trace = blockchainTraceDAO.queryByTraceId(traceId);
        return trace != null && trace.getBlockHash() != null && !trace.getBlockHash().isEmpty();
    }
    
    @Override
    public void recordProductionInfo(Long goodsId, String description, String operator) {
        BlockchainTrace trace = new BlockchainTrace();
        trace.setGoodsId(goodsId);
        trace.setTraceStep("Production");
        trace.setDescription(description);
        trace.setOperator(operator);
        trace.setTraceTime(new Date());
        saveTrace(trace);
    }
    
    @Override
    public void recordTransportInfo(Long goodsId, String description, String operator, String location) {
        BlockchainTrace trace = new BlockchainTrace();
        trace.setGoodsId(goodsId);
        trace.setTraceStep("Transport");
        trace.setDescription(description);
        trace.setOperator(operator);
        trace.setLocation(location);
        trace.setTraceTime(new Date());
        saveTrace(trace);
    }
    
    @Override
    public void recordStorageInfo(Long goodsId, String description, String operator, String location) {
        BlockchainTrace trace = new BlockchainTrace();
        trace.setGoodsId(goodsId);
        trace.setTraceStep("Storage");
        trace.setDescription(description);
        trace.setOperator(operator);
        trace.setLocation(location);
        trace.setTraceTime(new Date());
        saveTrace(trace);
    }
    
    @Override
    public void recordSalesInfo(Long goodsId, String description, String operator) {
        BlockchainTrace trace = new BlockchainTrace();
        trace.setGoodsId(goodsId);
        trace.setTraceStep("Sales");
        trace.setDescription(description);
        trace.setOperator(operator);
        trace.setTraceTime(new Date());
        saveTrace(trace);
    }
}
