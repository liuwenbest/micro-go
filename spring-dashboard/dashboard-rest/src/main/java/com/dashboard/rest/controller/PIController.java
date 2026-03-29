package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetPIBasicRequest;
import com.dashboard.grpc.GetPIBasicResponse;
import com.dashboard.grpc.GetPIBehaviorRequest;
import com.dashboard.grpc.GetPIBehaviorResponse;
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
@RequestMapping("/api/pi")
public class PIController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/basic")
    public Map<String, Object> getPIBasic() {
        GetPIBasicRequest request = GetPIBasicRequest.newBuilder().build();

        GetPIBasicResponse response = dashboardStub.getPIBasic(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("totalUsers", response.getData().getTotalUsers());
            data.put("change", response.getData().getChange());
            data.put("changeRate", response.getData().getChangeRate());
            data.put("totalAsset", response.getData().getTotalAsset());

            List<Map<String, Object>> assetDistribution = response.getData().getAssetDistributionList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("name", item.getName());
                    map.put("value", item.getValue());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("assetDistribution", assetDistribution);

            List<Map<String, Object>> demographics = response.getData().getDemographicsList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("job", item.getJob());
                    map.put("percentage", item.getPercentage());
                    map.put("avgAsset", item.getAvgAsset());
                    map.put("avgTradeFrequency", item.getAvgTradeFrequency());
                    map.put("avgFundCount", item.getAvgFundCount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("demographics", demographics);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/behavior")
    public Map<String, Object> getPIBehavior(@RequestParam(defaultValue = "stock") String type) {
        GetPIBehaviorRequest request = GetPIBehaviorRequest.newBuilder()
                .setType(type)
                .build();

        GetPIBehaviorResponse response = dashboardStub.getPIBehavior(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("type", response.getData().getType());
            data.put("avgTradeAmount", response.getData().getAvgTradeAmount());
            data.put("avgTradeFrequency", response.getData().getAvgTradeFrequency());
            data.put("avgHoldingPeriod", response.getData().getAvgHoldingPeriod());

            List<Map<String, Object>> moneyFlow = response.getData().getMoneyFlowList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("from", item.getFrom());
                    map.put("to", item.getTo());
                    map.put("value", item.getValue());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("moneyFlow", moneyFlow);
        }
        result.put("data", data);

        return result;
    }
}
