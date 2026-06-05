package com.prasanth.api_gateway_simulation.Config;

import com.prasanth.api_gateway_simulation.interceptor.GatewayInterceptor;
import com.prasanth.api_gateway_simulation.interceptor.RequestAuditInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GatewayConfig  implements WebMvcConfigurer {
    private final GatewayInterceptor gatewayInterceptor;
    private final RequestAuditInterceptor requestAuditInterceptor;

    public GatewayConfig(
            GatewayInterceptor gatewayInterceptor,
            RequestAuditInterceptor requestAuditInterceptor) {

        this.gatewayInterceptor = gatewayInterceptor;
        this.requestAuditInterceptor = requestAuditInterceptor;
    }

    @Override
    public void addInterceptors(
            InterceptorRegistry registry) {

        registry.addInterceptor(gatewayInterceptor)
                .addPathPatterns("/api/**");

        registry.addInterceptor(requestAuditInterceptor)
                .addPathPatterns("/api/**");
        registry.addInterceptor(gatewayInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/swagger-ui/**","/v3/api-docs/**");
    }
}
