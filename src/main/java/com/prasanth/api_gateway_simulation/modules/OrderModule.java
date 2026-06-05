package com.prasanth.api_gateway_simulation.modules;

import com.prasanth.api_gateway_simulation.DTO.GatewayResult;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OrderModule {
    public GatewayResult execute() {
        return new GatewayResult("ORDER-SERVICE",
                "Order details retrieved successfully",
                LocalDateTime.now());

    }
}
