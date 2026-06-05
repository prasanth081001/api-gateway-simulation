package com.prasanth.api_gateway_simulation.routing;

import com.prasanth.api_gateway_simulation.DTO.GatewayResult;
import com.prasanth.api_gateway_simulation.modules.OrderModule;
import com.prasanth.api_gateway_simulation.modules.ProductModule;
import com.prasanth.api_gateway_simulation.modules.UserModule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RouteEngine {
    private final UserModule userModule;
    private final OrderModule orderModule;
    private final ProductModule productModule;

    public GatewayResult process(String routeName){
        return switch (routeName.toUpperCase()){
            case "USERS"-> userModule.execute();
            case "ORDERS"->orderModule.execute();
            case "PRODUCTS"->productModule.execute();
            default -> throw new RuntimeException("Route Not Found:" +routeName);
        };
    }
}
