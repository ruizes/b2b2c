package com.shopping.foundation.dao.impl;

import com.shopping.core.base.GenericDAO;
import com.shopping.foundation.dao.CrossBorderOrderDAO;
import com.shopping.foundation.domain.CrossBorderOrder;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CrossBorderOrderDAOImpl extends GenericDAO<CrossBorderOrder> implements CrossBorderOrderDAO {
    @Override
    public CrossBorderOrder queryByOrderId(String orderId) {
        String hql = "from CrossBorderOrder where orderId = :orderId";
        Map<String, Object> params = new HashMap<>();
        params.put("orderId", orderId);
        List<CrossBorderOrder> orders = find(hql, params, 0, 1);
        return orders != null && !orders.isEmpty() ? orders.get(0) : null;
    }
    
    @Override
    public CrossBorderOrder queryByDeclarationNo(String declarationNo) {
        String hql = "from CrossBorderOrder where declarationNo = :declarationNo";
        Map<String, Object> params = new HashMap<>();
        params.put("declarationNo", declarationNo);
        List<CrossBorderOrder> orders = find(hql, params, 0, 1);
        return orders != null && !orders.isEmpty() ? orders.get(0) : null;
    }
    
    @Override
    public List<CrossBorderOrder> queryByAuditStatus(String auditStatus) {
        String hql = "from CrossBorderOrder where auditStatus = :auditStatus order by addTime desc";
        Map<String, Object> params = new HashMap<>();
        params.put("auditStatus", auditStatus);
        return find(hql, params, 0, -1);
    }
    
    @Override
    public List<CrossBorderOrder> queryByCustomsClearanceStatus(String customsClearanceStatus) {
        String hql = "from CrossBorderOrder where customsClearanceStatus = :customsClearanceStatus order by addTime desc";
        Map<String, Object> params = new HashMap<>();
        params.put("customsClearanceStatus", customsClearanceStatus);
        return find(hql, params, 0, -1);
    }
}
