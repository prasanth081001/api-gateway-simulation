package com.prasanth.api_gateway_simulation.interceptor;

import com.prasanth.api_gateway_simulation.audit.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class RequestAuditInterceptor implements HandlerInterceptor {
    private final AuditService auditService;

    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex){
        auditService.saveLog(
                request.getRequestURI(),
                request.getMethod(),
                response.getStatus()
        );
    }
}
