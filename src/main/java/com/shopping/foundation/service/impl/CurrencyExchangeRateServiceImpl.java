package com.shopping.foundation.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.shopping.core.dao.GenericDAO;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.dao.CurrencyExchangeRateDAO;
import com.shopping.foundation.domain.CurrencyExchangeRate;
import com.shopping.foundation.service.ICurrencyExchangeRateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CurrencyExchangeRateServiceImpl implements ICurrencyExchangeRateService {
    @Autowired
    private CurrencyExchangeRateDAO currencyExchangeRateDAO;
    
    @Override
    public boolean save(CurrencyExchangeRate rate) {
        try {
            this.currencyExchangeRateDAO.save(rate);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(CurrencyExchangeRate rate) {
        try {
            this.currencyExchangeRateDAO.update(rate);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(Long id) {
        try {
            this.currencyExchangeRateDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public CurrencyExchangeRate getObjById(Long id) {
        return this.currencyExchangeRateDAO.get(id);
    }
    
    @Override
    public IPageList list(IQueryObject properties) {
        return this.currencyExchangeRateDAO.list(properties);
    }
    
    @Override
    public CurrencyExchangeRate queryByCurrency(String fromCurrency, String toCurrency) {
        return this.currencyExchangeRateDAO.queryByCurrency(fromCurrency, toCurrency);
    }
    
    @Override
    public List<CurrencyExchangeRate> queryAllEffective() {
        return this.currencyExchangeRateDAO.queryAllEffective();
    }
    
    @Override
    public BigDecimal convertCurrency(BigDecimal amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        CurrencyExchangeRate rate = queryByCurrency(fromCurrency, toCurrency);
        if (rate == null) {
            throw new RuntimeException("No exchange rate found for " + fromCurrency + " to " + toCurrency);
        }
        return amount.multiply(rate.getExchange_rate());
    }
    
    @Override
    public void batchUpdateRates(List<CurrencyExchangeRate> rates) {
        for (CurrencyExchangeRate rate : rates) {
            update(rate);
        }
    }
}
