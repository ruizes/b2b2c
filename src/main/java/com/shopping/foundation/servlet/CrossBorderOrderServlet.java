package com.shopping.foundation.servlet;

import com.shopping.core.tools.CommUtil;
import com.shopping.foundation.domain.CrossBorderOrder;
import com.shopping.foundation.service.ICrossBorderOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/cross-border")
public class CrossBorderOrderServlet {
    @Autowired
    private ICrossBorderOrderService crossBorderOrderService;
    
    @RequestMapping(value = "/order/{orderId}", method = RequestMethod.GET)
    @ResponseBody
    public CrossBorderOrder getOrder(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        return crossBorderOrderService.queryCrossBorderOrderByOrderId(orderId);
    }
    
    @RequestMapping(value = "/order/audit/{orderId}", method = RequestMethod.POST)
    @ResponseBody
    public Map auditOrder(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        String auditStatus = request.getParameter("auditStatus");
        crossBorderOrderService.auditCrossBorderOrder(orderId, auditStatus);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/order/clearance/{orderId}", method = RequestMethod.POST)
    @ResponseBody
    public Map updateClearanceStatus(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        String clearanceStatus = request.getParameter("clearanceStatus");
        crossBorderOrderService.updateCustomsClearanceStatus(orderId, clearanceStatus);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/order/logistics/{orderId}", method = RequestMethod.POST)
    @ResponseBody
    public Map updateLogistics(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        String logisticsNo = request.getParameter("logisticsNo");
        String company = request.getParameter("company");
        crossBorderOrderService.updateInternationalLogistics(orderId, logisticsNo, company);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/currency/convert", method = RequestMethod.GET)
    @ResponseBody
    public Map convertCurrency(HttpServletRequest request, HttpServletResponse response) {
        BigDecimal amount = new BigDecimal(request.getParameter("amount"));
        String sourceCurrency = request.getParameter("sourceCurrency");
        String targetCurrency = request.getParameter("targetCurrency");
        BigDecimal convertedAmount = crossBorderOrderService.convertCurrency(amount, sourceCurrency, targetCurrency);
        return Map.of("amount", convertedAmount);
    }
    
    @RequestMapping(value = "/order/declaration/{orderId}", method = RequestMethod.POST)
    @ResponseBody
    public Map generateDeclaration(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        crossBorderOrderService.generateDeclaration(orderId);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/order/declaration/update/{orderId}", method = RequestMethod.POST)
    @ResponseBody
    public Map updateDeclarationInfo(@PathVariable String orderId, HttpServletRequest request, HttpServletResponse response) {
        String declarationNo = request.getParameter("declarationNo");
        crossBorderOrderService.updateDeclarationInfo(orderId, declarationNo);
        return Map.of("success", true);
    }
}
