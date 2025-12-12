package com.shopping.foundation.dao;

import java.util.List;
import com.shopping.core.dao.IEntityDAO;
import com.shopping.foundation.domain.CrossBorderOrder;

public interface CrossBorderOrderDAO extends IEntityDAO<CrossBorderOrder> {
    // 根据订单ID查询跨境订单
    CrossBorderOrder queryByOrderId(Long orderId);
    
    // 根据报关单编号查询跨境订单
    CrossBorderOrder queryByDeclarationNo(String declarationNo);
    
    // 根据审核状态查询跨境订单
    List<CrossBorderOrder> queryByAuditStatus(String auditStatus);
    
    // 根据清关状态查询跨境订单
    List<CrossBorderOrder> queryByCustomsClearanceStatus(String customsClearanceStatus);
}
