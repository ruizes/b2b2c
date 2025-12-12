package com.shopping.foundation.service;

import java.util.List;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.domain.InternationalLogistics;

public interface IInternationalLogisticsService {
    // 保存物流信息
    boolean save(InternationalLogistics logistics);
    
    // 更新物流信息
    boolean update(InternationalLogistics logistics);
    
    // 删除物流信息
    boolean delete(Long id);
    
    // 查询物流信息
    InternationalLogistics getObjById(Long id);
    
    // 分页查询
    IPageList list(IQueryObject properties);
    
    // 根据订单ID查询物流信息
    List<InternationalLogistics> queryByOrderId(Long orderId);
    
    // 根据物流单号查询物流信息
    InternationalLogistics queryByLogisticsNo(String logisticsNo);
    
    // 更新物流状态
    boolean updateLogisticsStatus(String logisticsNo, String status);
    
    // 更新物流轨迹
    boolean updateLogisticsTrace(String logisticsNo, String trace);
    
    // 查询物流轨迹
    String getLogisticsTrace(String logisticsNo);
}
