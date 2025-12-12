package com.shopping.foundation.dao;

import java.util.List;
import com.shopping.core.dao.IEntityDAO;
import com.shopping.foundation.domain.CurrencyExchangeRate;

public interface CurrencyExchangeRateDAO extends IEntityDAO<CurrencyExchangeRate> {
    // 根据源货币和目标货币查询汇率
    CurrencyExchangeRate queryByCurrency(String fromCurrency, String toCurrency);
    
    // 查询所有生效的汇率
    List<CurrencyExchangeRate> queryAllEffective();
    
    // 根据货币代码查询所有相关汇率
    List<CurrencyExchangeRate> queryByFromCurrency(String fromCurrency);
}
