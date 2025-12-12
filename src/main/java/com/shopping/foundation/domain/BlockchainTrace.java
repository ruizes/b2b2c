package com.shopping.foundation.domain;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import com.shopping.core.domain.IdEntity;

@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Entity
@Table(name = "shopping_blockchain_trace")
public class BlockchainTrace extends IdEntity {
    /**
     * UID
     */
    private static final long serialVersionUID = 1L;
    
    // 溯源记录唯一标识
    private String trace_id;
    
    // 关联商品
    @ManyToOne(fetch = FetchType.LAZY)
    private Goods goods;
    
    // 区块哈希
    private String block_hash;
    
    // 上一个区块哈希
    private String previous_block_hash;
    
    // 交易哈希
    private String transaction_hash;
    
    // 记录类型（生产、运输、质检、销售等）
    private String record_type;
    
    // 记录内容
    @Lob
    @Column(columnDefinition = "LongText")
    private String record_content;
    
    // 操作人
    private String operator;
    
    // 操作时间
    private Date operate_time;
    
    // 位置信息
    private String location;
    
    // 设备信息
    private String device_info;
    
    // 数字签名
    private String digital_signature;
    
    // 验证状态
    private boolean verified;
    
    public String getTrace_id() {
        return trace_id;
    }
    
    public void setTrace_id(String trace_id) {
        this.trace_id = trace_id;
    }
    
    public Goods getGoods() {
        return goods;
    }
    
    public void setGoods(Goods goods) {
        this.goods = goods;
    }
    
    public String getBlock_hash() {
        return block_hash;
    }
    
    public void setBlock_hash(String block_hash) {
        this.block_hash = block_hash;
    }
    
    public String getPrevious_block_hash() {
        return previous_block_hash;
    }
    
    public void setPrevious_block_hash(String previous_block_hash) {
        this.previous_block_hash = previous_block_hash;
    }
    
    public String getTransaction_hash() {
        return transaction_hash;
    }
    
    public void setTransaction_hash(String transaction_hash) {
        this.transaction_hash = transaction_hash;
    }
    
    public String getRecord_type() {
        return record_type;
    }
    
    public void setRecord_type(String record_type) {
        this.record_type = record_type;
    }
    
    public String getRecord_content() {
        return record_content;
    }
    
    public void setRecord_content(String record_content) {
        this.record_content = record_content;
    }
    
    public String getOperator() {
        return operator;
    }
    
    public void setOperator(String operator) {
        this.operator = operator;
    }
    
    public Date getOperate_time() {
        return operate_time;
    }
    
    public void setOperate_time(Date operate_time) {
        this.operate_time = operate_time;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getDevice_info() {
        return device_info;
    }
    
    public void setDevice_info(String device_info) {
        this.device_info = device_info;
    }
    
    public String getDigital_signature() {
        return digital_signature;
    }
    
    public void setDigital_signature(String digital_signature) {
        this.digital_signature = digital_signature;
    }
    
    public boolean isVerified() {
        return verified;
    }
    
    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}
