package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetStockTradeRequest;
import com.dashboard.grpc.GetStockTradeResponse;
import com.dashboard.grpc.GetFundTradeRequest;
import com.dashboard.grpc.GetFundTradeResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/trade")
public class TradeController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/stock")
    public Map<String, Object> getStockTrade(@RequestParam(defaultValue = "execution") String type) {
        GetStockTradeRequest request = GetStockTradeRequest.newBuilder()
                .setType(type)
                .build();

        GetStockTradeResponse response = dashboardStub.getStockTrade(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("type", response.getData().getType());

            List<Map<String, Object>> executionTime = response.getData().getExecutionTimeList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("time", item.getTime());
                    map.put("avgTime", item.getAvgTime());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("executionTime", executionTime);

            List<Map<String, Object>> marketComparison = response.getData().getMarketComparisonList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("market", item.getMarket());
                    map.put("avgTime", item.getAvgTime());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("marketComparison", marketComparison);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/fund")
    public Map<String, Object> getFundTrade(@RequestParam(defaultValue = "销售情况") String type) {
        GetFundTradeRequest request = GetFundTradeRequest.newBuilder()
                .setType(type)
                .build();

        GetFundTradeResponse response = dashboardStub.getFundTrade(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("type", response.getData().getType());

            List<Map<String, Object>> salesByType = response.getData().getSalesByTypeList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", item.getType());
                    map.put("amount", item.getAmount());
                    map.put("count", item.getCount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("salesByType", salesByType);
        }
        result.put("data", data);

        return result;
    }
}
