package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetFinanceCustomerRequest;
import com.dashboard.grpc.GetFinanceCustomerResponse;
import com.dashboard.grpc.GetFinanceStockRequest;
import com.dashboard.grpc.GetFinanceStockResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/customer")
    public Map<String, Object> getFinanceCustomer() {
        GetFinanceCustomerRequest request = GetFinanceCustomerRequest.newBuilder().build();

        GetFinanceCustomerResponse response = dashboardStub.getFinanceCustomer(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("totalUsers", response.getData().getTotalUsers());

            List<Map<String, Object>> userDistribution = response.getData().getUserDistributionList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", item.getType());
                    map.put("count", item.getCount());
                    map.put("percentage", item.getPercentage());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("userDistribution", userDistribution);

            if (response.getData().hasFinancingSize()) {
                Map<String, Object> financingSize = new HashMap<>();
                financingSize.put("avgSize", response.getData().getFinancingSize().getAvgSize());
                financingSize.put("medianSize", response.getData().getFinancingSize().getMedianSize());
                financingSize.put("p25Size", response.getData().getFinancingSize().getP25Size());
                financingSize.put("p75Size", response.getData().getFinancingSize().getP75Size());
                financingSize.put("maxSize", response.getData().getFinancingSize().getMaxSize());
                data.put("financingSize", financingSize);
            }

            List<Map<String, Object>> financingPurpose = response.getData().getFinancingPurposeList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("purpose", item.getPurpose());
                    map.put("percentage", item.getPercentage());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("financingPurpose", financingPurpose);

            List<Map<String, Object>> riskAssessment = response.getData().getRiskAssessmentList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", item.getType());
                    map.put("defaultRate", item.getDefaultRate());
                    map.put("overdueRate", item.getOverdueRate());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("riskAssessment", riskAssessment);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/stock")
    public Map<String, Object> getFinanceStock() {
        GetFinanceStockRequest request = GetFinanceStockRequest.newBuilder().build();

        GetFinanceStockResponse response = dashboardStub.getFinanceStock(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            List<Map<String, Object>> hotStocks = response.getData().getHotStocksList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("stock", item.getStock());
                    map.put("financingBalance", item.getFinancingBalance());
                    map.put("marketCapRatio", item.getMarketCapRatio());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("hotStocks", hotStocks);

            List<Map<String, Object>> financingTrend = response.getData().getFinancingTrendList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("date", item.getDate());
                    map.put("buyAmount", item.getBuyAmount());
                    map.put("sellAmount", item.getSellAmount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("financingTrend", financingTrend);

            List<Map<String, Object>> marginRatio = response.getData().getMarginRatioList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("stock", item.getStock());
                    map.put("ratio", item.getRatio());
                    map.put("priceVolatility", item.getPriceVolatility());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("marginRatio", marginRatio);
        }
        result.put("data", data);

        return result;
    }
}
