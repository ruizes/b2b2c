package com.shopping.foundation.dao.impl;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.shopping.core.dao.GenericDAO;
import com.shopping.foundation.dao.CrossBorderOrderDAO;
import com.shopping.foundation.domain.CrossBorderOrder;

@Repository
public class CrossBorderOrderDAOImpl extends GenericDAO<CrossBorderOrder> implements CrossBorderOrderDAO {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public CrossBorderOrder queryByOrderId(Long orderId) {
        String hql = "from CrossBorderOrder where order_id = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, orderId);
        return (CrossBorderOrder) query.uniqueResult();
    }

    @Override
    public CrossBorderOrder queryByDeclarationNo(String declarationNo) {
        String hql = "from CrossBorderOrder where declaration_no = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, declarationNo);
        return (CrossBorderOrder) query.uniqueResult();
    }

    @Override
    public List<CrossBorderOrder> queryByAuditStatus(String auditStatus) {
        String hql = "from CrossBorderOrder where audit_status = ? order by addTime desc";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, auditStatus);
        return query.list();
    }

    @Override
    public List<CrossBorderOrder> queryByCustomsClearanceStatus(String customsClearanceStatus) {
        String hql = "from CrossBorderOrder where customs_clearance_status = ? order by addTime desc";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, customsClearanceStatus);
        return query.list();
    }
}