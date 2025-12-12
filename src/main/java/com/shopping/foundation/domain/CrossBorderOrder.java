package com.shopping.foundation.domain;

import com.shopping.core.domain.IdEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="shopping_cross_border_order")
public class CrossBorderOrder extends IdEntity {
    @Column(nullable = false, length = 64)
    private String orderId;
    
    @Column(length = 64)
    private String declarationNo;
    
    @Column(length = 32)
    private String auditStatus;
    
    @Column(length = 32)
    private String customsClearanceStatus;
    
    @Column(length = 64)
    private String currencyCode;
    
    private BigDecimal exchangeRate;
    
    @Column(length = 64)
    private String internationalLogisticsNo;
    
    @Column(length = 64)
    private String logisticsCompany;
    
    @Column(length = 255)
    private String destinationCountry;
    
    @Column(length = 255)
    private String destinationAddress;
    
    @Column(length = 64)
    private String consignee;
    
    @Column(length = 32)
    private String consigneePhone;
    
    private Date auditTime;
    
    private Date customsClearanceTime;
    
    private Date internationalDeliveryTime;
    
    @Column(length = 255)
    private String remarks;
    
    public String getOrderId() {
        return orderId;
    }
    
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public String getDeclarationNo() {
        return declarationNo;
    }
    
    public void setDeclarationNo(String declarationNo) {
        this.declarationNo = declarationNo;
    }
    
    public String getAuditStatus() {
        return auditStatus;
    }
    
    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }
    
    public String getCustomsClearanceStatus() {
        return customsClearanceStatus;
    }
    
    public void setCustomsClearanceStatus(String customsClearanceStatus) {
        this.customsClearanceStatus = customsClearanceStatus;
    }
    
    public String getCurrencyCode() {
        return currencyCode;
    }
    
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
    
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }
    
    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
    
    public String getInternationalLogisticsNo() {
        return internationalLogisticsNo;
    }
    
    public void setInternationalLogisticsNo(String internationalLogisticsNo) {
        this.internationalLogisticsNo = internationalLogisticsNo;
    }
    
    public String getLogisticsCompany() {
        return logisticsCompany;
    }
    
    public void setLogisticsCompany(String logisticsCompany) {
        this.logisticsCompany = logisticsCompany;
    }
    
    public String getDestinationCountry() {
        return destinationCountry;
    }
    
    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }
    
    public String getDestinationAddress() {
        return destinationAddress;
    }
    
    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }
    
    public String getConsignee() {
        return consignee;
    }
    
    public void setConsignee(String consignee) {
        this.consignee = consignee;
    }
    
    public String getConsigneePhone() {
        return consigneePhone;
    }
    
    public void setConsigneePhone(String consigneePhone) {
        this.consigneePhone = consigneePhone;
    }
    
    public Date getAuditTime() {
        return auditTime;
    }
    
    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }
    
    public Date getCustomsClearanceTime() {
        return customsClearanceTime;
    }
    
    public void setCustomsClearanceTime(Date customsClearanceTime) {
        this.customsClearanceTime = customsClearanceTime;
    }
    
    public Date getInternationalDeliveryTime() {
        return internationalDeliveryTime;
    }
    
    public void setInternationalDeliveryTime(Date internationalDeliveryTime) {
        this.internationalDeliveryTime = internationalDeliveryTime;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
