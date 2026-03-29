package com.dashboard.rest.controller;

import com.dashboard.grpc.DashboardServiceGrpc;
import com.dashboard.grpc.LoginRequest;
import com.dashboard.grpc.LoginResponse;
import com.dashboard.grpc.GetAuthInfoRequest;
import com.dashboard.grpc.GetAuthInfoResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GrpcClient("dashboard-data")
    private DashboardServiceGrpc.DashboardServiceBlockingStub dashboardStub;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> loginRequest) {
        LoginRequest request = LoginRequest.newBuilder()
                .setUsername(loginRequest.getOrDefault("username", ""))
                .setPassword(loginRequest.getOrDefault("password", ""))
                .build();

        LoginResponse response = dashboardStub.login(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("token", response.getData().getToken());

            Map<String, Object> user = new HashMap<>();
            if (response.getData().hasUser()) {
                user.put("id", response.getData().getUser().getId());
                user.put("username", response.getData().getUser().getUsername());
                user.put("role", response.getData().getUser().getRole());
                user.put("permissions", response.getData().getUser().getPermissionsList());
            }
            data.put("user", user);
        }
        result.put("data", data);

        return result;
    }

    @GetMapping("/info")
    public Map<String, Object> getAuthInfo() {
        GetAuthInfoRequest request = GetAuthInfoRequest.newBuilder().build();

        GetAuthInfoResponse response = dashboardStub.getAuthInfo(request);

        Map<String, Object> result = new HashMap<>();
        result.put("code", response.getCode());
        result.put("message", response.getMessage());

        Map<String, Object> data = new HashMap<>();
        if (response.hasData()) {
            data.put("id", response.getData().getId());
            data.put("username", response.getData().getUsername());
            data.put("role", response.getData().getRole());
            data.put("permissions", response.getData().getPermissionsList());
        }
        result.put("data", data);

        return result;
    }
}
