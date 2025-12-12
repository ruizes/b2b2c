package com.shopping.foundation.dao;

import com.shopping.core.dao.IGenericDAO;
import com.shopping.foundation.domain.CurrencyExchangeRate;
import java.math.BigDecimal;

public interface CurrencyExchangeRateDAO extends IGenericDAO<CurrencyExchangeRate> {
    BigDecimal getExchangeRate(String sourceCurrency, String targetCurrency);
    CurrencyExchangeRate getLatestExchangeRate(String sourceCurrency, String targetCurrency);
}
