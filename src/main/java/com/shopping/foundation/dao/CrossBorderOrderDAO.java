package com.shopping.foundation.dao;

import com.shopping.core.dao.IGenericDAO;
import com.shopping.foundation.domain.CrossBorderOrder;
import java.util.List;

public interface CrossBorderOrderDAO extends IGenericDAO<CrossBorderOrder> {
    CrossBorderOrder queryByOrderId(String orderId);
    CrossBorderOrder queryByDeclarationNo(String declarationNo);
    List<CrossBorderOrder> queryByAuditStatus(String auditStatus);
    List<CrossBorderOrder> queryByCustomsClearanceStatus(String customsClearanceStatus);
}
