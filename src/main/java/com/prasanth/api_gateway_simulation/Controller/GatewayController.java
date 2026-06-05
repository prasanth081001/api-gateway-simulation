package com.prasanth.api_gateway_simulation.Controller;

import com.prasanth.api_gateway_simulation.DTO.GatewayResult;
import com.prasanth.api_gateway_simulation.routing.RouteEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GatewayController {
    private final RouteEngine routeEngine;

    @GetMapping("/users")
    public GatewayResult getUsers() {
        return routeEngine.process("USERS");
    }

    @GetMapping("/orders")
    public GatewayResult getOrders() {
        return routeEngine.process("ORDERS");
    }

    @GetMapping("/products")
    public GatewayResult getProducts() {
        return routeEngine.process("PRODUCTS");
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "API Gateway Running Successfully";
    }

    @GetMapping("/gateway-info")
    public String gatewayInfo() {
        return "API Gateway Simulation Version 1.0";
    }
}
