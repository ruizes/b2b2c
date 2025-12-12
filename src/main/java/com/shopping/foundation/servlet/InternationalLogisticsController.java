package com.shopping.foundation.servlet;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.shopping.foundation.domain.InternationalLogistics;
import com.shopping.foundation.service.IInternationalLogisticsService;

@Controller
@RequestMapping("/crossborder/logistics")
public class InternationalLogisticsController {
    @Autowired
    private IInternationalLogisticsService internationalLogisticsService;
    
    @RequestMapping("/getByOrder")
    @ResponseBody
    public InternationalLogistics getByOrder(HttpServletRequest request, HttpServletResponse response) {
        String orderId = request.getParameter("orderId");
        return internationalLogisticsService.queryByOrderId(orderId);
    }
    
    @RequestMapping("/getByWaybill")
    @ResponseBody
    public InternationalLogistics getByWaybill(HttpServletRequest request, HttpServletResponse response) {
        String waybillNo = request.getParameter("waybillNo");
        return internationalLogisticsService.queryByWaybillNo(waybillNo);
    }
    
    @RequestMapping("/updateStatus")
    @ResponseBody
    public boolean updateStatus(HttpServletRequest request, HttpServletResponse response) {
        Long logisticsId = Long.parseLong(request.getParameter("logisticsId"));
        String status = request.getParameter("status");
        return internationalLogisticsService.updateLogisticsStatus(logisticsId, status);
    }
    
    @RequestMapping("/updateTracking")
    @ResponseBody
    public boolean updateTracking(HttpServletRequest request, HttpServletResponse response) {
        Long logisticsId = Long.parseLong(request.getParameter("logisticsId"));
        String trackingInfo = request.getParameter("trackingInfo");
        return internationalLogisticsService.updateLogisticsTracking(logisticsId, trackingInfo);
    }
    
    @RequestMapping("/getTracking")
    @ResponseBody
    public String getTracking(HttpServletRequest request, HttpServletResponse response) {
        Long logisticsId = Long.parseLong(request.getParameter("logisticsId"));
        return internationalLogisticsService.getLogisticsTracking(logisticsId);
    }
    
    @RequestMapping("/list")
    @ResponseBody
    public List<InternationalLogistics> listLogistics(HttpServletRequest request, HttpServletResponse response) {
        return internationalLogisticsService.queryAll();
    }
}
