package com.shopping.foundation.dao.impl;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.shopping.core.dao.GenericDAO;
import com.shopping.foundation.dao.BlockchainTraceDAO;
import com.shopping.foundation.domain.BlockchainTrace;

@Repository
public class BlockchainTraceDAOImpl extends GenericDAO<BlockchainTrace> implements BlockchainTraceDAO {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<BlockchainTrace> queryByGoodsId(Long goodsId) {
        String hql = "from BlockchainTrace where goods.id = ? order by addTime desc";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, goodsId);
        return query.list();
    }

    @Override
    public BlockchainTrace queryByTraceId(String traceId) {
        String hql = "from BlockchainTrace where trace_id = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, traceId);
        return (BlockchainTrace) query.uniqueResult();
    }

    @Override
    public BlockchainTrace queryByBlockHash(String blockHash) {
        String hql = "from BlockchainTrace where block_hash = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, blockHash);
        return (BlockchainTrace) query.uniqueResult();
    }

    @Override
    public BlockchainTrace queryByTransactionHash(String transactionHash) {
        String hql = "from BlockchainTrace where transaction_hash = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, transactionHash);
        return (BlockchainTrace) query.uniqueResult();
    }
}