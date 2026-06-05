package com.prasanth.api_gateway_simulation.modules;

import com.prasanth.api_gateway_simulation.DTO.GatewayResult;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserModule {
    public GatewayResult execute() {
        return new GatewayResult("USER_SERVICE",
                "User information fetched successfully",
                LocalDateTime.now());
    }
}
