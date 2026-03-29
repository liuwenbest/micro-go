package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.GetAccountProcessRequest;
import com.dashboard.grpc.GetAccountProcessResponse;
import com.dashboard.grpc.GetAccountExceptionRequest;
import com.dashboard.grpc.GetAccountExceptionResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @GetMapping("/process")
    public Map<String, Object> getAccountProcess() {
        GetAccountProcessRequest request = GetAccountProcessRequest.newBuilder().build();

        GetAccountProcessResponse response = dashboardStub.getAccountProcess(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            List<Map<String, Object>> funnel = response.getData().getFunnelList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("stage", item.getStage());
                    map.put("count", item.getCount());
                    map.put("conversion", item.getConversion());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("funnel", funnel);

            List<Map<String, Object>> stageTime = response.getData().getStageTimeList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("stage", item.getStage());
                    map.put("avgTime", item.getAvgTime());
                    map.put("medianTime", item.getMedianTime());
                    map.put("p25Time", item.getP25Time());
                    map.put("p75Time", item.getP75Time());
                    map.put("maxTime", item.getMaxTime());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("stageTime", stageTime);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/exception")
    public Map<String, Object> getAccountException() {
        GetAccountExceptionRequest request = GetAccountExceptionRequest.newBuilder().build();

        GetAccountExceptionResponse response = dashboardStub.getAccountException(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            List<Map<String, Object>> exceptionTypes = response.getData().getExceptionTypesList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", item.getType());
                    map.put("count", item.getCount());
                    map.put("percentage", item.getPercentage());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("exceptionTypes", exceptionTypes);

            List<Map<String, Object>> exceptionStages = response.getData().getExceptionStagesList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("stage", item.getStage());
                    map.put("count", item.getCount());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("exceptionStages", exceptionStages);

            List<Map<String, Object>> exceptionHandling = response.getData().getExceptionHandlingList().stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", item.getType());
                    map.put("avgHandleTime", item.getAvgHandleTime());
                    map.put("maxHandleTime", item.getMaxHandleTime());
                    map.put("successRate", item.getSuccessRate());
                    return map;
                })
                .collect(Collectors.toList());
            data.put("exceptionHandling", exceptionHandling);
        }
        result.put("data", data);

        return result;
    }
}
