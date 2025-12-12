package com.shopping.foundation.domain;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import com.shopping.core.domain.IdEntity;

@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Entity
@Table(name = "shopping_currency_exchange_rate")
public class CurrencyExchangeRate extends IdEntity {
    /**
     * UID
     */
    private static final long serialVersionUID = 1L;
    
    // 源货币代码
    private String from_currency;
    
    // 目标货币代码
    private String to_currency;
    
    // 汇率
    @Column(precision = 12, scale = 6)
    private BigDecimal exchange_rate;
    
    // 生效时间
    private Date effective_time;
    
    // 失效时间
    private Date expire_time;
    
    // 数据来源
    private String data_source;
    
    // 状态
    private int status;
    
    public String getFrom_currency() {
        return from_currency;
    }
    
    public void setFrom_currency(String from_currency) {
        this.from_currency = from_currency;
    }
    
    public String getTo_currency() {
        return to_currency;
    }
    
    public void setTo_currency(String to_currency) {
        this.to_currency = to_currency;
    }
    
    public BigDecimal getExchange_rate() {
        return exchange_rate;
    }
    
    public void setExchange_rate(BigDecimal exchange_rate) {
        this.exchange_rate = exchange_rate;
    }
    
    public Date getEffective_time() {
        return effective_time;
    }
    
    public void setEffective_time(Date effective_time) {
        this.effective_time = effective_time;
    }
    
    public Date getExpire_time() {
        return expire_time;
    }
    
    public void setExpire_time(Date expire_time) {
        this.expire_time = expire_time;
    }
    
    public String getDataSource() {
        return data_source;
    }
    
    public void setDataSource(String data_source) {
        this.data_source = data_source;
    }
    
    public int getStatus() {
        return status;
    }
    
    public void setStatus(int status) {
        this.status = status;
    }
}
