package com.shopping.foundation.domain;

import com.shopping.core.domain.IdEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="shopping_currency_exchange_rate")
public class CurrencyExchangeRate extends IdEntity {
    @Column(nullable = false, length = 10)
    private String sourceCurrency;
    
    @Column(nullable = false, length = 10)
    private String targetCurrency;
    
    @Column(nullable = false, precision = 12, scale = 6)
    private BigDecimal exchangeRate;
    
    private Date effectiveDate;
    
    private Date expiryDate;
    
    @Column(length = 64)
    private String dataSource;
    
    @Column(length = 32)
    private String status;
    
    public String getSourceCurrency() {
        return sourceCurrency;
    }
    
    public void setSourceCurrency(String sourceCurrency) {
        this.sourceCurrency = sourceCurrency;
    }
    
    public String getTargetCurrency() {
        return targetCurrency;
    }
    
    public void setTargetCurrency(String targetCurrency) {
        this.targetCurrency = targetCurrency;
    }
    
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }
    
    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
    
    public Date getEffectiveDate() {
        return effectiveDate;
    }
    
    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
    
    public Date getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getDataSource() {
        return dataSource;
    }
    
    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
