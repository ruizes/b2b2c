package com.shopping.foundation.service;

import java.util.List;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.domain.CrossBorderOrder;

public interface ICrossBorderOrderService {
    // 保存跨境订单
    boolean save(CrossBorderOrder order);
    
    // 更新跨境订单
    boolean update(CrossBorderOrder order);
    
    // 删除跨境订单
    boolean delete(Long id);
    
    // 查询跨境订单
    CrossBorderOrder getObjById(Long id);
    
    // 分页查询
    IPageList list(IQueryObject properties);
    
    // 根据订单ID查询跨境订单
    CrossBorderOrder queryByOrderId(Long orderId);
    
    // 根据报关单编号查询跨境订单
    CrossBorderOrder queryByDeclarationNo(String declarationNo);
    
    // 审核跨境订单
    boolean auditOrder(Long orderId, String auditStatus, String auditor);
    
    // 更新清关状态
    boolean updateCustomsClearanceStatus(Long orderId, String status);
    
    // 更新报关信息
    boolean updateDeclarationInfo(Long orderId, String declarationNo, String status);
    
    // 生成报关单
    String generateDeclaration(Long orderId);
}
