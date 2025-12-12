package com.shopping.foundation.servlet;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.shopping.foundation.domain.CrossBorderOrder;
import com.shopping.foundation.service.ICrossBorderOrderService;

@Controller
@RequestMapping("/crossborder/order")
public class CrossBorderOrderController {
    @Autowired
    private ICrossBorderOrderService crossBorderOrderService;
    
    @RequestMapping("/list")
    @ResponseBody
    public List<CrossBorderOrder> listOrders(HttpServletRequest request, HttpServletResponse response) {
        return crossBorderOrderService.queryAll();
    }
    
    @RequestMapping("/get")
    @ResponseBody
    public CrossBorderOrder getOrder(HttpServletRequest request, HttpServletResponse response) {
        String orderId = request.getParameter("orderId");
        return crossBorderOrderService.queryByOrderId(orderId);
    }
    
    @RequestMapping("/audit")
    @ResponseBody
    public boolean auditOrder(HttpServletRequest request, HttpServletResponse response) {
        Long orderId = Long.parseLong(request.getParameter("orderId"));
        String status = request.getParameter("status");
        String auditor = request.getParameter("auditor");
        return crossBorderOrderService.auditOrder(orderId, status, auditor);
    }
    
    @RequestMapping("/generateDeclaration")
    @ResponseBody
    public String generateDeclaration(HttpServletRequest request, HttpServletResponse response) {
        Long orderId = Long.parseLong(request.getParameter("orderId"));
        return crossBorderOrderService.generateDeclaration(orderId);
    }
    
    @RequestMapping("/updateCustomsStatus")
    @ResponseBody
    public boolean updateCustomsStatus(HttpServletRequest request, HttpServletResponse response) {
        Long orderId = Long.parseLong(request.getParameter("orderId"));
        String status = request.getParameter("status");
        return crossBorderOrderService.updateCustomsClearanceStatus(orderId, status);
    }
    
    @RequestMapping("/updateDeclarationInfo")
    @ResponseBody
    public boolean updateDeclarationInfo(HttpServletRequest request, HttpServletResponse response) {
        Long orderId = Long.parseLong(request.getParameter("orderId"));
        String declarationInfo = request.getParameter("declarationInfo");
        return crossBorderOrderService.updateDeclarationInfo(orderId, declarationInfo);
    }
}
