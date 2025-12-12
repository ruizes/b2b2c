package com.shopping.foundation.servlet;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.shopping.foundation.domain.CurrencyExchangeRate;
import com.shopping.foundation.service.ICurrencyExchangeRateService;

@Controller
@RequestMapping("/crossborder/currency")
public class CurrencyExchangeRateController {
    @Autowired
    private ICurrencyExchangeRateService currencyExchangeRateService;
    
    @RequestMapping("/getRate")
    @ResponseBody
    public CurrencyExchangeRate getRate(HttpServletRequest request, HttpServletResponse response) {
        String sourceCurrency = request.getParameter("sourceCurrency");
        String targetCurrency = request.getParameter("targetCurrency");
        return currencyExchangeRateService.queryByCurrencyPair(sourceCurrency, targetCurrency);
    }
    
    @RequestMapping("/convert")
    @ResponseBody
    public double convertCurrency(HttpServletRequest request, HttpServletResponse response) {
        String sourceCurrency = request.getParameter("sourceCurrency");
        String targetCurrency = request.getParameter("targetCurrency");
        double amount = Double.parseDouble(request.getParameter("amount"));
        return currencyExchangeRateService.convertCurrency(sourceCurrency, targetCurrency, amount);
    }
    
    @RequestMapping("/list")
    @ResponseBody
    public List<CurrencyExchangeRate> listRates(HttpServletRequest request, HttpServletResponse response) {
        return currencyExchangeRateService.queryAll();
    }
    
    @RequestMapping("/listEffective")
    @ResponseBody
    public List<CurrencyExchangeRate> listEffectiveRates(HttpServletRequest request, HttpServletResponse response) {
        return currencyExchangeRateService.queryEffectiveRates();
    }
    
    @RequestMapping("/updateRate")
    @ResponseBody
    public boolean updateRate(HttpServletRequest request, HttpServletResponse response) {
        String sourceCurrency = request.getParameter("sourceCurrency");
        String targetCurrency = request.getParameter("targetCurrency");
        double rate = Double.parseDouble(request.getParameter("rate"));
        CurrencyExchangeRate rateObj = currencyExchangeRateService.queryByCurrencyPair(sourceCurrency, targetCurrency);
        if (rateObj != null) {
            rateObj.setExchange_rate(rate);
            currencyExchangeRateService.update(rateObj);
            return true;
        }
        return false;
    }
}
