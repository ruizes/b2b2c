package com.shopping.foundation.service.impl;

import com.shopping.foundation.dao.CrossBorderOrderDAO;
import com.shopping.foundation.dao.CurrencyExchangeRateDAO;
import com.shopping.foundation.domain.CrossBorderOrder;
import com.shopping.foundation.service.ICrossBorderOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class CrossBorderOrderServiceImpl implements ICrossBorderOrderService {
    @Autowired
    private CrossBorderOrderDAO crossBorderOrderDAO;
    
    @Autowired
    private CurrencyExchangeRateDAO currencyExchangeRateDAO;
    
    @Override
    public void saveCrossBorderOrder(CrossBorderOrder order) {
        order.setAddTime(new Date());
        order.setAuditStatus("Pending");
        order.setCustomsClearanceStatus("NotStarted");
        crossBorderOrderDAO.save(order);
    }
    
    @Override
    public void updateCrossBorderOrder(CrossBorderOrder order) {
        crossBorderOrderDAO.update(order);
    }
    
    @Override
    public void deleteCrossBorderOrder(Long id) {
        crossBorderOrderDAO.remove(id);
    }
    
    @Override
    public CrossBorderOrder getCrossBorderOrder(Long id) {
        return crossBorderOrderDAO.get(id);
    }
    
    @Override
    public CrossBorderOrder queryCrossBorderOrderByOrderId(String orderId) {
        return crossBorderOrderDAO.queryByOrderId(orderId);
    }
    
    @Override
    public CrossBorderOrder queryCrossBorderOrderByDeclarationNo(String declarationNo) {
        return crossBorderOrderDAO.queryByDeclarationNo(declarationNo);
    }
    
    @Override
    public List<CrossBorderOrder> queryCrossBorderOrderByAuditStatus(String auditStatus) {
        return crossBorderOrderDAO.queryByAuditStatus(auditStatus);
    }
    
    @Override
    public List<CrossBorderOrder> queryCrossBorderOrderByCustomsClearanceStatus(String customsClearanceStatus) {
        return crossBorderOrderDAO.queryByCustomsClearanceStatus(customsClearanceStatus);
    }
    
    @Override
    public void auditCrossBorderOrder(String orderId, String auditStatus) {
        CrossBorderOrder order = crossBorderOrderDAO.queryByOrderId(orderId);
        if (order != null) {
            order.setAuditStatus(auditStatus);
            order.setAuditTime(new Date());
            crossBorderOrderDAO.update(order);
        }
    }
    
    @Override
    public void updateCustomsClearanceStatus(String orderId, String clearanceStatus) {
        CrossBorderOrder order = crossBorderOrderDAO.queryByOrderId(orderId);
        if (order != null) {
            order.setCustomsClearanceStatus(clearanceStatus);
            order.setCustomsClearanceTime(new Date());
            crossBorderOrderDAO.update(order);
        }
    }
    
    @Override
    public void updateDeclarationInfo(String orderId, String declarationNo) {
        CrossBorderOrder order = crossBorderOrderDAO.queryByOrderId(orderId);
        if (order != null) {
            order.setDeclarationNo(declarationNo);
            crossBorderOrderDAO.update(order);
        }
    }
    
    @Override
    public void generateDeclaration(String orderId) {
        CrossBorderOrder order = crossBorderOrderDAO.queryByOrderId(orderId);
        if (order != null) {
            String declarationNo = "DECL-" + System.currentTimeMillis();
            order.setDeclarationNo(declarationNo);
            crossBorderOrderDAO.update(order);
        }
    }
    
    @Override
    public BigDecimal convertCurrency(BigDecimal amount, String sourceCurrency, String targetCurrency) {
        BigDecimal exchangeRate = currencyExchangeRateDAO.getExchangeRate(sourceCurrency, targetCurrency);
        if (exchangeRate != null) {
            return amount.multiply(exchangeRate);
        }
        return amount;
    }
    
    @Override
    public void updateInternationalLogistics(String orderId, String logisticsNo, String company) {
        CrossBorderOrder order = crossBorderOrderDAO.queryByOrderId(orderId);
        if (order != null) {
            order.setInternationalLogisticsNo(logisticsNo);
            order.setLogisticsCompany(company);
            order.setInternationalDeliveryTime(new Date());
            crossBorderOrderDAO.update(order);
        }
    }
}
