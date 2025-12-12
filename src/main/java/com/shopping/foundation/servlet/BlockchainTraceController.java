package com.shopping.foundation.servlet;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.shopping.foundation.domain.BlockchainTrace;
import com.shopping.foundation.service.IBlockchainTraceService;

@Controller
@RequestMapping("/blockchain/trace")
public class BlockchainTraceController {
    @Autowired
    private IBlockchainTraceService blockchainTraceService;
    
    @RequestMapping("/query")
    @ResponseBody
    public BlockchainTrace queryTrace(HttpServletRequest request, HttpServletResponse response) {
        String traceId = request.getParameter("traceId");
        return blockchainTraceService.queryByTraceId(traceId);
    }
    
    @RequestMapping("/queryByGoods")
    @ResponseBody
    public List<BlockchainTrace> queryByGoods(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = Long.parseLong(request.getParameter("goodsId"));
        return blockchainTraceService.queryByGoodsId(goodsId);
    }
    
    @RequestMapping("/verify")
    @ResponseBody
    public boolean verifyTrace(HttpServletRequest request, HttpServletResponse response) {
        String traceId = request.getParameter("traceId");
        return blockchainTraceService.verifyTrace(traceId);
    }
    
    @RequestMapping("/recordProduction")
    @ResponseBody
    public boolean recordProduction(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = Long.parseLong(request.getParameter("goodsId"));
        String content = request.getParameter("content");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        return blockchainTraceService.recordProduction(goodsId, content, operator, location);
    }
    
    @RequestMapping("/recordTransport")
    @ResponseBody
    public boolean recordTransport(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = Long.parseLong(request.getParameter("goodsId"));
        String content = request.getParameter("content");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        return blockchainTraceService.recordTransport(goodsId, content, operator, location);
    }
    
    @RequestMapping("/recordInspection")
    @ResponseBody
    public boolean recordInspection(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = Long.parseLong(request.getParameter("goodsId"));
        String content = request.getParameter("content");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        return blockchainTraceService.recordInspection(goodsId, content, operator, location);
    }
    
    @RequestMapping("/recordSale")
    @ResponseBody
    public boolean recordSale(HttpServletRequest request, HttpServletResponse response) {
        Long goodsId = Long.parseLong(request.getParameter("goodsId"));
        String content = request.getParameter("content");
        String operator = request.getParameter("operator");
        String location = request.getParameter("location");
        return blockchainTraceService.recordSale(goodsId, content, operator, location);
    }
    
    @RequestMapping("/generateQRCode")
    @ResponseBody
    public String generateQRCode(HttpServletRequest request, HttpServletResponse response) {
        String traceId = request.getParameter("traceId");
        return blockchainTraceService.generateTraceQRCode(traceId);
    }
}
