package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetIPOSubscriptionRequest;
import com.dashboard.grpc.GetIPOSubscriptionResponse;
import com.dashboard.grpc.GetIPOAnaalysisRequest;
import com.dashboard.grpc.GetIPOAnaalysisResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ipo")
public class IPOController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/subscription")
    public Map<String, Object> getIPOSubscription() {
        GetIPOSubscriptionRequest request = GetIPOSubscriptionRequest.newBuilder().build();

        GetIPOSubscriptionResponse response = dashboardStub.getIPOSubscription(request);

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

            List<Map<String, Object>> subscriptionAmount = response.getData().getSubscriptionAmountList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("project", item.getProject());
                    map.put("piAmount", item.getPiAmount());
                    map.put("regularAmount", item.getRegularAmount());
                    map.put("totalAmount", item.getTotalAmount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("subscriptionAmount", subscriptionAmount);

            List<Map<String, Object>> subscriptionMultiples = response.getData().getSubscriptionMultiplesList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("project", item.getProject());
                    map.put("multiple", item.getMultiple());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("subscriptionMultiples", subscriptionMultiples);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/analysis")
    public Map<String, Object> getIPOAnalysis() {
        GetIPOAnaalysisRequest request = GetIPOAnaalysisRequest.newBuilder().build();

        GetIPOAnaalysisResponse response = dashboardStub.getIPOAnaalysis(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            List<Map<String, Object>> projectPerformance = response.getData().getProjectPerformanceList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("project", item.getProject());
                    map.put("priceChange", item.getPriceChange());
                    map.put("avgReturn", item.getAvgReturn());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("projectPerformance", projectPerformance);

            List<Map<String, Object>> influenceFactors = response.getData().getInfluenceFactorsList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("factor", item.getFactor());
                    map.put("correlation", item.getCorrelation());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("influenceFactors", influenceFactors);

            List<Map<String, Object>> competitorComparison = response.getData().getCompetitorComparisonList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("competitor", item.getCompetitor());
                    map.put("subscriptionUsers", item.getSubscriptionUsers());
                    map.put("subscriptionAmount", item.getSubscriptionAmount());
                    map.put("multiple", item.getMultiple());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("competitorComparison", competitorComparison);
        }
        result.put("data", data);

        return result;
    }
}
