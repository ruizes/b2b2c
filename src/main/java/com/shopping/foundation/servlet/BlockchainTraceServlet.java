package com.shopping.foundation.servlet;

import com.shopping.core.tools.CommUtil;
import com.shopping.foundation.domain.BlockchainTrace;
import com.shopping.foundation.service.IBlockchainTraceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/trace")
public class BlockchainTraceServlet {
    @Autowired
    private IBlockchainTraceService blockchainTraceService;
    
    @RequestMapping(value = "/{goodsId}", method = RequestMethod.GET)
    @ResponseBody
    public List<BlockchainTrace> getTraceInfo(@PathVariable Long goodsId, HttpServletRequest request, HttpServletResponse response) {
        return blockchainTraceService.queryTraceByGoodsId(goodsId);
    }
    
    @RequestMapping(value = "/verify/{traceId}", method = RequestMethod.GET)
    @ResponseBody
    public Map verifyTrace(@PathVariable String traceId, HttpServletRequest request, HttpServletResponse response) {
        boolean result = blockchainTraceService.verifyTraceAuthenticity(traceId);
        return Map.of("success", result);
    }
    
    @RequestMapping(value = "/qr/{goodsId}", method = RequestMethod.GET)
    @ResponseBody
    public Map generateQRCode(@PathVariable Long goodsId, HttpServletRequest request, HttpServletResponse response) {
        String qrCode = blockchainTraceService.generateTraceQRCode(goodsId);
        return Map.of("qrCode", qrCode);
    }
    
    @RequestMapping(value = "/record/production", method = RequestMethod.POST)
    @ResponseBody
    public Map recordProduction(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = CommUtil.null2Long(request.getParameter("goodsId"));
        String description = request.getParameter("description");
        String operator = request.getParameter("operator");
        blockchainTraceService.recordProductionInfo(goodsId, description, operator);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/record/transport", method = RequestMethod.POST)
    @ResponseBody
    public Map recordTransport(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = CommUtil.null2Long(request.getParameter("goodsId"));
        String description = request.getParameter("description");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        blockchainTraceService.recordTransportInfo(goodsId, description, operator, location);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/record/storage", method = RequestMethod.POST)
    @ResponseBody
    public Map recordStorage(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = CommUtil.null2Long(request.getParameter("goodsId"));
        String description = request.getParameter("description");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        blockchainTraceService.recordStorageInfo(goodsId, description, operator, location);
        return Map.of("success", true);
    }
    
    @RequestMapping(value = "/record/sales", method = RequestMethod.POST)
    @ResponseBody
    public Map recordSales(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = CommUtil.null2Long(request.getParameter("goodsId"));
        String description = request.getParameter("description");
        String operator = request.getParameter("operator");
        blockchainTraceService.recordSalesInfo(goodsId, description, operator);
        return Map.of("success", true);
    }
}
