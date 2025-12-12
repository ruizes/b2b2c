package com.shopping.foundation.service;

import com.shopping.foundation.domain.CrossBorderOrder;
import java.math.BigDecimal;
import java.util.List;

public interface ICrossBorderOrderService {
    void saveCrossBorderOrder(CrossBorderOrder order);
    void updateCrossBorderOrder(CrossBorderOrder order);
    void deleteCrossBorderOrder(Long id);
    CrossBorderOrder getCrossBorderOrder(Long id);
    CrossBorderOrder queryCrossBorderOrderByOrderId(String orderId);
    CrossBorderOrder queryCrossBorderOrderByDeclarationNo(String declarationNo);
    List<CrossBorderOrder> queryCrossBorderOrderByAuditStatus(String auditStatus);
    List<CrossBorderOrder> queryCrossBorderOrderByCustomsClearanceStatus(String customsClearanceStatus);
    void auditCrossBorderOrder(String orderId, String auditStatus);
    void updateCustomsClearanceStatus(String orderId, String clearanceStatus);
    void updateDeclarationInfo(String orderId, String declarationNo);
    void generateDeclaration(String orderId);
    BigDecimal convertCurrency(BigDecimal amount, String sourceCurrency, String targetCurrency);
    void updateInternationalLogistics(String orderId, String logisticsNo, String company);
}
