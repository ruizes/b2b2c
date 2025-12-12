package com.shopping.foundation.domain;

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
@Table(name = "shopping_international_logistics")
public class InternationalLogistics extends IdEntity {
    /**
     * UID
     */
    private static final long serialVersionUID = 1L;
    
    // 物流单号
    private String logistics_no;
    
    // 关联订单
    @ManyToOne(fetch = FetchType.LAZY)
    private OrderForm order;
    
    // 物流公司
    private String logistics_company;
    
    // 起始国家/地区
    private String origin_country;
    
    // 目的国家/地区
    private String destination_country;
    
    // 物流状态
    private String status;
    
    // 物流轨迹
    @Lob
    @Column(columnDefinition = "LongText")
    private String logistics_trace;
    
    // 预计送达时间
    private Date estimated_delivery_time;
    
    // 实际送达时间
    private Date actual_delivery_time;
    
    // 清关状态
    private String customs_status;
    
    // 清关时间
    private Date customs_clearance_time;
    
    // 物流费用
    private double logistics_fee;
    
    // 货币类型
    private String currency_type;
    
    public String getLogistics_no() {
        return logistics_no;
    }
    
    public void setLogistics_no(String logistics_no) {
        this.logistics_no = logistics_no;
    }
    
    public OrderForm getOrder() {
        return order;
    }
    
    public void setOrder(OrderForm order) {
        this.order = order;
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getLogistics_trace() {
        return logistics_trace;
    }
    
    public void setLogistics_trace(String logistics_trace) {
        this.logistics_trace = logistics_trace;
    }
    
    public Date getEstimated_delivery_time() {
        return estimated_delivery_time;
    }
    
    public void setEstimated_delivery_time(Date estimated_delivery_time) {
        this.estimated_delivery_time = estimated_delivery_time;
    }
    
    public Date getActual_delivery_time() {
        return actual_delivery_time;
    }
    
    public void setActual_delivery_time(Date actual_delivery_time) {
        this.actual_delivery_time = actual_delivery_time;
    }
    
    public String getCustoms_status() {
        return customs_status;
    }
    
    public void setCustoms_status(String customs_status) {
        this.customs_status = customs_status;
    }
    
    public Date getCustoms_clearance_time() {
        return customs_clearance_time;
    }
    
    public void setCustoms_clearance_time(Date customs_clearance_time) {
        this.customs_clearance_time = customs_clearance_time;
    }
    
    public double getLogistics_fee() {
        return logistics_fee;
    }
    
    public void setLogistics_fee(double logistics_fee) {
        this.logistics_fee = logistics_fee;
    }
    
    public String getCurrency_type() {
        return currency_type;
    }
    
    public void setCurrency_type(String currency_type) {
        this.currency_type = currency_type;
    }
}
