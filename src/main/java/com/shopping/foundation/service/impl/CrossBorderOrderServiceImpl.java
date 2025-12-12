package com.shopping.foundation.service.impl;

import java.util.List;
import java.util.UUID;
import com.shopping.core.dao.GenericDAO;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.dao.CrossBorderOrderDAO;
import com.shopping.foundation.domain.CrossBorderOrder;
import com.shopping.foundation.service.ICrossBorderOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrossBorderOrderServiceImpl implements ICrossBorderOrderService {
    @Autowired
    private CrossBorderOrderDAO crossBorderOrderDAO;
    
    @Override
    public boolean save(CrossBorderOrder order) {
        try {
            this.crossBorderOrderDAO.save(order);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(CrossBorderOrder order) {
        try {
            this.crossBorderOrderDAO.update(order);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(Long id) {
        try {
            this.crossBorderOrderDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public CrossBorderOrder getObjById(Long id) {
        return this.crossBorderOrderDAO.get(id);
    }
    
    @Override
    public IPageList list(IQueryObject properties) {
        return this.crossBorderOrderDAO.list(properties);
    }
    
    @Override
    public CrossBorderOrder queryByOrderId(Long orderId) {
        return this.crossBorderOrderDAO.queryByOrderId(orderId);
    }
    
    @Override
    public CrossBorderOrder queryByDeclarationNo(String declarationNo) {
        return this.crossBorderOrderDAO.queryByDeclarationNo(declarationNo);
    }
    
    @Override
    public boolean auditOrder(Long orderId, String auditStatus, String auditor) {
        try {
            CrossBorderOrder order = getObjById(orderId);
            if (order == null) {
                return false;
            }
            order.setAudit_status(auditStatus);
            order.setAuditor(auditor);
            order.setAudit_time(new java.util.Date());
            this.crossBorderOrderDAO.update(order);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateCustomsClearanceStatus(Long orderId, String status) {
        try {
            CrossBorderOrder order = getObjById(orderId);
            if (order == null) {
                return false;
            }
            order.setCustoms_clearance_status(status);
            order.setCustoms_clearance_time(new java.util.Date());
            this.crossBorderOrderDAO.update(order);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateDeclarationInfo(Long orderId, String declarationNo, String status) {
        try {
            CrossBorderOrder order = getObjById(orderId);
            if (order == null) {
                return false;
            }
            order.setDeclaration_no(declarationNo);
            order.setDeclaration_status(status);
            order.setDeclaration_time(new java.util.Date());
            this.crossBorderOrderDAO.update(order);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public String generateDeclaration(Long orderId) {
        // 生成报关单的逻辑
        String declarationNo = "DECL_" + UUID.randomUUID().toString();
        // 这里可以添加生成报关单的具体逻辑
        return declarationNo;
    }
}
