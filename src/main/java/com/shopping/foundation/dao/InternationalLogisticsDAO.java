package com.shopping.foundation.dao;

import java.util.List;
import com.shopping.core.dao.IEntityDAO;
import com.shopping.foundation.domain.InternationalLogistics;

public interface InternationalLogisticsDAO extends IEntityDAO<InternationalLogistics> {
    // 根据订单ID查询物流信息
    List<InternationalLogistics> queryByOrderId(Long orderId);
    
    // 根据物流单号查询物流信息
    InternationalLogistics queryByLogisticsNo(String logisticsNo);
    
    // 根据物流公司查询物流信息
    List<InternationalLogistics> queryByLogisticsCompany(String logisticsCompany);
    
    // 根据状态查询物流信息
    List<InternationalLogistics> queryByStatus(String status);
}
