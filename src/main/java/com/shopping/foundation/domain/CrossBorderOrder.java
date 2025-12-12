package com.shopping.foundation.domain;

import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import com.shopping.core.domain.IdEntity;

@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Entity
@Table(name = "shopping_cross_border_order")
public class CrossBorderOrder extends IdEntity {
    /**
     * UID
     */
    private static final long serialVersionUID = 1L;
    
    // 关联原订单
    @ManyToOne(fetch = FetchType.LAZY)
    private OrderForm order;
    
    // 订单币种
    private String currency_type;
    
    // 订单金额（原币种）
    @Column(precision = 12, scale = 2)
    private BigDecimal original_amount;
    
    // 汇率
    @Column(precision = 12, scale = 6)
    private BigDecimal exchange_rate;
    
    // 转换后的金额（本币）
    @Column(precision = 12, scale = 2)
    private BigDecimal converted_amount;
    
    // 支付币种
    private String payment_currency;
    
    // 支付金额
    @Column(precision = 12, scale = 2)
    private BigDecimal payment_amount;
    
    // 关税
    @Column(precision = 12, scale = 2)
    private BigDecimal tariff;
    
    // 增值税
    @Column(precision = 12, scale = 2)
    private BigDecimal vat;
    
    // 消费税
    @Column(precision = 12, scale = 2)
    private BigDecimal consumption_tax;
    
    // 报关单编号
    private String declaration_no;
    
    // 报关状态
    private String declaration_status;
    
    // 报关时间
    private java.util.Date declaration_time;
    
    // 清关状态
    private String customs_clearance_status;
    
    // 清关时间
    private java.util.Date customs_clearance_time;
    
    // 物流状态
    private String logistics_status;
    
    // 物流单号
    private String logistics_no;
    
    // 物流公司
    private String logistics_company;
    
    // 起始国家/地区
    private String origin_country;
    
    // 目的国家/地区
    private String destination_country;
    
    // 收货人姓名
    private String consignee_name;
    
    // 收货人电话
    private String consignee_phone;
    
    // 收货人地址
    private String consignee_address;
    
    // 邮政编码
    private String zip_code;
    
    // 身份证号/护照号
    private String id_card_no;
    
    // 身份证照片URL
    private String id_card_photo_url;
    
    // 审核状态
    private String audit_status;
    
    // 审核时间
    private java.util.Date audit_time;
    
    // 审核人
    private String auditor;
    
    // 备注
    private String remark;
    
    public OrderForm getOrder() {
        return order;
    }
    
    public void setOrder(OrderForm order) {
        this.order = order;
    }
    
    public String getCurrency_type() {
        return currency_type;
    }
    
    public void setCurrency_type(String currency_type) {
        this.currency_type = currency_type;
    }
    
    public BigDecimal getOriginal_amount() {
        return original_amount;
    }
    
    public void setOriginal_amount(BigDecimal original_amount) {
        this.original_amount = original_amount;
    }
    
    public BigDecimal getExchange_rate() {
        return exchange_rate;
    }
    
    public void setExchange_rate(BigDecimal exchange_rate) {
        this.exchange_rate = exchange_rate;
    }
    
    public BigDecimal getConverted_amount() {
        return converted_amount;
    }
    
    public void setConverted_amount(BigDecimal converted_amount) {
        this.converted_amount = converted_amount;
    }
    
    public String getPayment_currency() {
        return payment_currency;
    }
    
    public void setPayment_currency(String payment_currency) {
        this.payment_currency = payment_currency;
    }
    
    public BigDecimal getPayment_amount() {
        return payment_amount;
    }
    
    public void setPayment_amount(BigDecimal payment_amount) {
        this.payment_amount = payment_amount;
    }
    
    public BigDecimal getTariff() {
        return tariff;
    }
    
    public void setTariff(BigDecimal tariff) {
        this.tariff = tariff;
    }
    
    public BigDecimal getVat() {
        return vat;
    }
    
    public void setVat(BigDecimal vat) {
        this.vat = vat;
    }
    
    public BigDecimal getConsumption_tax() {
        return consumption_tax;
    }
    
    public void setConsumption_tax(BigDecimal consumption_tax) {
        this.consumption_tax = consumption_tax;
    }
    
    public String getDeclaration_no() {
        return declaration_no;
    }
    
    public void setDeclaration_no(String declaration_no) {
        this.declaration_no = declaration_no;
    }
    
    public String getDeclaration_status() {
        return declaration_status;
    }
    
    public void setDeclaration_status(String declaration_status) {
        this.declaration_status = declaration_status;
    }
    
    public java.util.Date getDeclaration_time() {
        return declaration_time;
    }
    
    public void setDeclaration_time(java.util.Date declaration_time) {
        this.declaration_time = declaration_time;
    }
    
    public String getCustoms_clearance_status() {
        return customs_clearance_status;
    }
    
    public void setCustoms_clearance_status(String customs_clearance_status) {
        this.customs_clearance_status = customs_clearance_status;
    }
    
    public java.util.Date getCustoms_clearance_time() {
        return customs_clearance_time;
    }
    
    public void setCustoms_clearance_time(java.util.Date customs_clearance_time) {
        this.customs_clearance_time = customs_clearance_time;
    }
    
    public String getLogistics_status() {
        return logistics_status;
    }
    
    public void setLogistics_status(String logistics_status) {
        this.logistics_status = logistics_status;
    }
    
    public String getLogistics_no() {
        return logistics_no;
    }
    
    public void setLogistics_no(String logistics_no) {
        this.logistics_no = logistics_no;
    }
    
    public String getLogistics_company() {
        return logistics_company;
    }
    
    public void setLogistics_company(String logistics_company) {
        this.logistics_company = logistics_company;
    }
    
    public String getOrigin_country() {
        return origin_country;
    }
    
    public void setOrigin_country(String origin_country) {
        this.origin_country = origin_country;
    }
    
    public String getDestination_country() {
        return destination_country;
    }
    
    public void setDestination_country(String destination_country) {
        this.destination_country = destination_country;
    }
    
    public String getConsignee_name() {
        return consignee_name;
    }
    
    public void setConsignee_name(String consignee_name) {
        this.consignee_name = consignee_name;
    }
    
    public String getConsignee_phone() {
        return consignee_phone;
    }
    
    public void setConsignee_phone(String consignee_phone) {
        this.consignee_phone = consignee_phone;
    }
    
    public String getConsignee_address() {
        return consignee_address;
    }
    
    public void setConsignee_address(String consignee_address) {
        this.consignee_address = consignee_address;
    }
    
    public String getZip_code() {
        return zip_code;
    }
    
    public void setZip_code(String zip_code) {
        this.zip_code = zip_code;
    }
    
    public String getId_card_no() {
        return id_card_no;
    }
    
    public void setId_card_no(String id_card_no) {
        this.id_card_no = id_card_no;
    }
    
    public String getId_card_photo_url() {
        return id_card_photo_url;
    }
    
    public void setId_card_photo_url(String id_card_photo_url) {
        this.id_card_photo_url = id_card_photo_url;
    }
    
    public String getAudit_status() {
        return audit_status;
    }
    
    public void setAudit_status(String audit_status) {
        this.audit_status = audit_status;
    }
    
    public java.util.Date getAudit_time() {
        return audit_time;
    }
    
    public void setAudit_time(java.util.Date audit_time) {
        this.audit_time = audit_time;
    }
    
    public String getAuditor() {
        return auditor;
    }
    
    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
}
