package com.prasanth.api_gateway_simulation.modules;

import com.prasanth.api_gateway_simulation.DTO.GatewayResult;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ProductModule {
    public GatewayResult execute(){
        return new GatewayResult("PRODUCT-SERVICE",
                "Product catalog loaded successfully",
                LocalDateTime.now());
    }
}
