package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetCoreIndicatorsRequest;
import com.dashboard.grpc.GetCoreIndicatorsResponse;
import com.dashboard.grpc.GetPerformanceRequest;
import com.dashboard.grpc.GetPerformanceResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/core-indicators")
    public Map<String, Object> getCoreIndicators(@RequestParam(defaultValue = "1m") String period) {
        GetCoreIndicatorsRequest request = GetCoreIndicatorsRequest.newBuilder()
                .setPeriod(period)
                .build();

        GetCoreIndicatorsResponse response = dashboardStub.getCoreIndicators(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());
        
        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("registeredUsers", Map.of(
                "value", response.getData().getRegisteredUsers().getValue(),
                "change", response.getData().getRegisteredUsers().getChange(),
                "changeRate", response.getData().getRegisteredUsers().getChangeRate()
            ));
            data.put("accountCount", Map.of("value", 5000, "change", 200, "changeRate", 4.1));
            data.put("activeUsers", Map.of("value", 8000, "change", 100, "changeRate", 1.2));
            data.put("depositUsers", Map.of("value", 4500, "change", 150, "changeRate", 3.5));
            data.put("depositAmount", Map.of("value", 10000000, "change", 500000, "changeRate", 5.0));
            data.put("stockTradeUsers", Map.of("value", 3000, "change", 50, "changeRate", 1.6));
            data.put("stockTradeAmount", Map.of("value", 50000000, "change", -200000, "changeRate", -0.4));
            data.put("fundTradeUsers", Map.of("value", 1500, "change", 300, "changeRate", 25.0));
            data.put("fundTradeAmount", Map.of("value", 5000000, "change", 1000000, "changeRate", 25.0));
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/performance")
    public Map<String, Object> getPerformance(@RequestParam(defaultValue = "1m") String period) {
        GetPerformanceRequest request = GetPerformanceRequest.newBuilder()
                .setPeriod(period)
                .build();

        GetPerformanceResponse response = dashboardStub.getPerformance(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());
        
        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("stockRevenue", response.getData().getStockRevenue());
            data.put("fundRevenue", response.getData().getFundRevenue());
            
            List<Map<String, Object>> revenueStructure = response.getData().getRevenueStructureList().stream()
                .map(item -> Map.of("name", (Object)item.getName(), "value", item.getValue()))
                .collect(Collectors.toList());
            data.put("revenueStructure", revenueStructure);
            
            List<Map<String, Object>> revenueTrend = response.getData().getRevenueTrendList().stream()
                .map(item -> Map.of("month", (Object)item.getMonth(), "stock", item.getStock(), "fund", item.getFund()))
                .collect(Collectors.toList());
            data.put("revenueTrend", revenueTrend);
            
            data.put("revenueChange", Map.of(
                "yoy", response.getData().getRevenueChange().getYoy(),
                "mom", response.getData().getRevenueChange().getMom()
            ));
            
            data.put("depositNetGrowth", response.getData().getDepositNetGrowth());
            
            List<Map<String, Object>> depositTrend = response.getData().getDepositTrendList().stream()
                .map(item -> Map.of("month", (Object)item.getMonth(), "value", item.getValue()))
                .collect(Collectors.toList());
            data.put("depositTrend", depositTrend);
            
            data.put("depositWithdrawalRatio", response.getData().getDepositWithdrawalRatio());
        }
        result.put("data", data);

        return result;
    }
}
