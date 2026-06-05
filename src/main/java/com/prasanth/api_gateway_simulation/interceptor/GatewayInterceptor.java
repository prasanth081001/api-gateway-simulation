package com.prasanth.api_gateway_simulation.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class GatewayInterceptor implements HandlerInterceptor {
    private static final String VALID_API_KEY="PRASANTH2026";

    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception{
        System.out.println("interceptor executed");
        String apiKey=request.getHeader("X-API-KEY");
        if (apiKey ==null||!VALID_API_KEY.equals(apiKey)){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or Missing API Key");
            return false;
        }
        return true;
    }
}
