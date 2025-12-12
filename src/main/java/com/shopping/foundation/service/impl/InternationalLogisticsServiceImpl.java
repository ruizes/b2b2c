package com.shopping.foundation.service.impl;

import java.util.List;
import com.shopping.core.dao.GenericDAO;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.dao.InternationalLogisticsDAO;
import com.shopping.foundation.domain.InternationalLogistics;
import com.shopping.foundation.service.IInternationalLogisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InternationalLogisticsServiceImpl implements IInternationalLogisticsService {
    @Autowired
    private InternationalLogisticsDAO internationalLogisticsDAO;
    
    @Override
    public boolean save(InternationalLogistics logistics) {
        try {
            this.internationalLogisticsDAO.save(logistics);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(InternationalLogistics logistics) {
        try {
            this.internationalLogisticsDAO.update(logistics);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(Long id) {
        try {
            this.internationalLogisticsDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public InternationalLogistics getObjById(Long id) {
        return this.internationalLogisticsDAO.get(id);
    }
    
    @Override
    public IPageList list(IQueryObject properties) {
        return this.internationalLogisticsDAO.list(properties);
    }
    
    @Override
    public List<InternationalLogistics> queryByOrderId(Long orderId) {
        return this.internationalLogisticsDAO.queryByOrderId(orderId);
    }
    
    @Override
    public InternationalLogistics queryByLogisticsNo(String logisticsNo) {
        return this.internationalLogisticsDAO.queryByLogisticsNo(logisticsNo);
    }
    
    @Override
    public boolean updateLogisticsStatus(String logisticsNo, String status) {
        try {
            InternationalLogistics logistics = queryByLogisticsNo(logisticsNo);
            if (logistics == null) {
                return false;
            }
            logistics.setStatus(status);
            this.internationalLogisticsDAO.update(logistics);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateLogisticsTrace(String logisticsNo, String trace) {
        try {
            InternationalLogistics logistics = queryByLogisticsNo(logisticsNo);
            if (logistics == null) {
                return false;
            }
            logistics.setLogistics_trace(trace);
            this.internationalLogisticsDAO.update(logistics);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public String getLogisticsTrace(String logisticsNo) {
        InternationalLogistics logistics = queryByLogisticsNo(logisticsNo);
        if (logistics == null) {
            return null;
        }
        return logistics.getLogistics_trace();
    }
}
