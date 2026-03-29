package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetDrilldownDetailRequest;
import com.dashboard.grpc.GetDrilldownDetailResponse;
import com.dashboard.grpc.GetDrilldownTrendRequest;
import com.dashboard.grpc.GetDrilldownTrendResponse;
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
@RequestMapping("/api/drilldown")
public class DrilldownController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/detail")
    public Map<String, Object> getDrilldownDetail(
            @RequestParam(defaultValue = "customer") String type,
            @RequestParam(defaultValue = "") String id,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {

        GetDrilldownDetailRequest request = GetDrilldownDetailRequest.newBuilder()
                .setType(type)
                .setId(id)
                .setPage(page)
                .setPageSize(pageSize)
                .build();

        GetDrilldownDetailResponse response = dashboardStub.getDrilldownDetail(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("total", response.getData().getTotal());
            data.put("page", response.getData().getPage());
            data.put("pageSize", response.getData().getPageSize());

            List<Map<String, Object>> list = response.getData().getListList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", item.getId());
                    map.put("customerId", item.getCustomerId());
                    map.put("name", item.getName());
                    map.put("age", item.getAge());
                    map.put("region", item.getRegion());
                    map.put("asset", item.getAsset());
                    map.put("tradeAmount", item.getTradeAmount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("list", list);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/trend")
    public Map<String, Object> getDrilldownTrend(
            @RequestParam(defaultValue = "indicator") String type,
            @RequestParam(defaultValue = "") String id,
            @RequestParam(defaultValue = "1m") String period) {

        GetDrilldownTrendRequest request = GetDrilldownTrendRequest.newBuilder()
                .setType(type)
                .setId(id)
                .setPeriod(period)
                .build();

        GetDrilldownTrendResponse response = dashboardStub.getDrilldownTrend(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("type", response.getData().getType());
            data.put("name", response.getData().getName());

            List<Map<String, Object>> trend = response.getData().getTrendList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("date", item.getDate());
                    map.put("value", item.getValue());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("trend", trend);
        }
        result.put("data", data);

        return result;
    }
}
