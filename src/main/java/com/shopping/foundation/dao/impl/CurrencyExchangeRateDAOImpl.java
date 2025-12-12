package com.shopping.foundation.dao.impl;

import com.shopping.core.base.GenericDAO;
import com.shopping.foundation.dao.CurrencyExchangeRateDAO;
import com.shopping.foundation.domain.CurrencyExchangeRate;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CurrencyExchangeRateDAOImpl extends GenericDAO<CurrencyExchangeRate> implements CurrencyExchangeRateDAO {
    @Override
    public BigDecimal getExchangeRate(String sourceCurrency, String targetCurrency) {
        CurrencyExchangeRate rate = getLatestExchangeRate(sourceCurrency, targetCurrency);
        return rate != null ? rate.getExchangeRate() : null;
    }
    
    @Override
    public CurrencyExchangeRate getLatestExchangeRate(String sourceCurrency, String targetCurrency) {
        String hql = "from CurrencyExchangeRate where sourceCurrency = :sourceCurrency and targetCurrency = :targetCurrency and status = 'Active' order by effectiveDate desc";
        Map<String, Object> params = new HashMap<>();
        params.put("sourceCurrency", sourceCurrency);
        params.put("targetCurrency", targetCurrency);
        List<CurrencyExchangeRate> rates = find(hql, params, 0, 1);
        return rates != null && !rates.isEmpty() ? rates.get(0) : null;
    }
}
