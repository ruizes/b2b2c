package com.shopping.core.dao.impl;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.shopping.core.dao.IGenericDAO;

@Repository
@Transactional
public class GenericDAOImpl<T> implements IGenericDAO<T> {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public T get(Serializable paramSerializable) {
        return (T) this.sessionFactory.getCurrentSession().get(getEntityClass(), paramSerializable);
    }

    @Override
    public void save(T paramT) {
        this.sessionFactory.getCurrentSession().save(paramT);
    }

    @Override
    public void remove(Serializable paramSerializable) {
        this.sessionFactory.getCurrentSession().delete(get(paramSerializable));
    }

    @Override
    public void update(T paramT) {
        this.sessionFactory.getCurrentSession().update(paramT);
    }

    @Override
    public T getBy(String paramString, Object paramObject) {
        String hql = "from " + getEntityClass().getName() + " where " + paramString + " = ?";
        Query query = this.sessionFactory.getCurrentSession().createQuery(hql);
        query.setParameter(0, paramObject);
        return (T) query.uniqueResult();
    }

    @Override
    public List executeNamedQuery(String paramString, Object[] paramArrayOfObject, int paramInt1, int paramInt2) {
        Query query = this.sessionFactory.getCurrentSession().getNamedQuery(paramString);
        if (paramArrayOfObject != null && paramArrayOfObject.length > 0) {
            for (int i = 0; i < paramArrayOfObject.length; i++) {
                query.setParameter(i, paramArrayOfObject[i]);
            }
        }
        query.setFirstResult(paramInt1);
        query.setMaxResults(paramInt2);
        return query.list();
    }

    @Override
    public List<T> find(String paramString, Map paramMap, int paramInt1, int paramInt2) {
        Query query = this.sessionFactory.getCurrentSession().createQuery(paramString);
        if (paramMap != null && !paramMap.isEmpty()) {
            for (Object key : paramMap.keySet()) {
                query.setParameter((String) key, paramMap.get(key));
            }
        }
        query.setFirstResult(paramInt1);
        query.setMaxResults(paramInt2);
        return query.list();
    }

    @Override
    public List query(String paramString, Map paramMap, int paramInt1, int paramInt2) {
        Query query = this.sessionFactory.getCurrentSession().createQuery(paramString);
        if (paramMap != null && !paramMap.isEmpty()) {
            for (Object key : paramMap.keySet()) {
                query.setParameter((String) key, paramMap.get(key));
            }
        }
        query.setFirstResult(paramInt1);
        query.setMaxResults(paramInt2);
        return query.list();
    }

    @Override
    public int batchUpdate(String paramString, Object[] paramArrayOfObject) {
        Query query = this.sessionFactory.getCurrentSession().createQuery(paramString);
        if (paramArrayOfObject != null && paramArrayOfObject.length > 0) {
            for (int i = 0; i < paramArrayOfObject.length; i++) {
                query.setParameter(i, paramArrayOfObject[i]);
            }
        }
        return query.executeUpdate();
    }

    @Override
    public List executeNativeNamedQuery(String paramString) {
        Query query = this.sessionFactory.getCurrentSession().getNamedQuery(paramString);
        return query.list();
    }

    @Override
    public List executeNativeQuery(String paramString, Object[] paramArrayOfObject, int paramInt1, int paramInt2) {
        Query query = this.sessionFactory.getCurrentSession().createSQLQuery(paramString);
        if (paramArrayOfObject != null && paramArrayOfObject.length > 0) {
            for (int i = 0; i < paramArrayOfObject.length; i++) {
                query.setParameter(i, paramArrayOfObject[i]);
            }
        }
        query.setFirstResult(paramInt1);
        query.setMaxResults(paramInt2);
        return query.list();
    }

    @Override
    public int executeNativeSQL(String paramString) {
        Query query = this.sessionFactory.getCurrentSession().createSQLQuery(paramString);
        return query.executeUpdate();
    }

    @Override
    public void flush() {
        this.sessionFactory.getCurrentSession().flush();
    }

    private Class<T> getEntityClass() {
        return (Class<T>) ((java.lang.reflect.ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }
}