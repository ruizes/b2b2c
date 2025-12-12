package com.shopping.foundation.service;

import java.math.BigDecimal;
import java.util.List;
import com.shopping.core.query.support.IPageList;
import com.shopping.core.query.support.IQueryObject;
import com.shopping.foundation.domain.CurrencyExchangeRate;

public interface ICurrencyExchangeRateService {
    // 保存汇率
    boolean save(CurrencyExchangeRate rate);
    
    // 更新汇率
    boolean update(CurrencyExchangeRate rate);
    
    // 删除汇率
    boolean delete(Long id);
    
    // 查询汇率
    CurrencyExchangeRate getObjById(Long id);
    
    // 分页查询
    IPageList list(IQueryObject properties);
    
    // 根据源货币和目标货币查询汇率
    CurrencyExchangeRate queryByCurrency(String fromCurrency, String toCurrency);
    
    // 查询所有生效的汇率
    List<CurrencyExchangeRate> queryAllEffective();
    
    // 转换货币
    BigDecimal convertCurrency(BigDecimal amount, String fromCurrency, String toCurrency);
    
    // 批量更新汇率
    void batchUpdateRates(List<CurrencyExchangeRate> rates);
}
