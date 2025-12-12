package com.shopping.foundation.domain;

import com.shopping.core.domain.IdEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name="shopping_blockchain_trace")
public class BlockchainTrace extends IdEntity {
    @Column(nullable = false)
    private Long goodsId;
    
    @Column(nullable = false, length = 64)
    private String traceId;
    
    @Column(length = 128)
    private String blockHash;
    
    @Column(length = 128)
    private String transactionHash;
    
    @Column(nullable = false)
    private String traceStep;
    
    @Column(length = 255)
    private String description;
    
    @Column(length = 64)
    private String operator;
    
    private Date traceTime;
    
    private String location;
    
    private String equipment;
    
    public Long getGoodsId() {
        return goodsId;
    }
    
    public void setGoodsId(Long goodsId) {
        this.goodsId = goodsId;
    }
    
    public String getTraceId() {
        return traceId;
    }
    
    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }
    
    public String getBlockHash() {
        return blockHash;
    }
    
    public void setBlockHash(String blockHash) {
        this.blockHash = blockHash;
    }
    
    public String getTransactionHash() {
        return transactionHash;
    }
    
    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }
    
    public String getTraceStep() {
        return traceStep;
    }
    
    public void setTraceStep(String traceStep) {
        this.traceStep = traceStep;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getOperator() {
        return operator;
    }
    
    public void setOperator(String operator) {
        this.operator = operator;
    }
    
    public Date getTraceTime() {
        return traceTime;
    }
    
    public void setTraceTime(Date traceTime) {
        this.traceTime = traceTime;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getEquipment() {
        return equipment;
    }
    
    public void setEquipment(String equipment) {
        this.equipment = equipment;
    }
}
