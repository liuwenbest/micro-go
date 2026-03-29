package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetCustomerBehaviorRequest;
import com.dashboard.grpc.GetCustomerBehaviorResponse;
import com.dashboard.grpc.GetCustomerDistributionRequest;
import com.dashboard.grpc.GetCustomerDistributionResponse;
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
@RequestMapping("/api/customer")
public class CustomerController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/distribution")
    public Map<String, Object> getDistribution(@RequestParam(defaultValue = "age") String dimension) {
        GetCustomerDistributionRequest request = GetCustomerDistributionRequest.newBuilder()
                .setDimension(dimension)
                .build();

        GetCustomerDistributionResponse response = dashboardStub.getCustomerDistribution(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());
        
        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("dimension", response.getData().getDimension());
            
            List<Map<String, Object>> distribution = response.getData().getDistributionList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("name", item.getName());
                    map.put("value", item.getValue());
                    map.put("totalAsset", item.getTotalAsset());
                    map.put("avgAsset", item.getAvgAsset());
                    map.put("avgTradeAmount", item.getAvgTradeAmount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("distribution", distribution);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/behavior")
    public Map<String, Object> getBehavior(@RequestParam(defaultValue = "retention") String type) {
        GetCustomerBehaviorRequest request = GetCustomerBehaviorRequest.newBuilder()
                .setType(type)
                .build();

        GetCustomerBehaviorResponse response = dashboardStub.getCustomerBehavior(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());
        
        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("type", response.getData().getType());
            data.put("industryAverage", response.getData().getIndustryAverage());
            data.put("competitorAverage", response.getData().getCompetitorAverage());
            
            List<Map<String, Object>> trend = response.getData().getTrendList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("quarter", item.getQuarter());
                    map.put("retentionRate", item.getRetentionRate());
                    map.put("churnRate", item.getChurnRate());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("trend", trend);
        }
        result.put("data", data);

        return result;
    }
}
