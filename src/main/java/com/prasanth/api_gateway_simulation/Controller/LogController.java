package com.prasanth.api_gateway_simulation.Controller;

import com.prasanth.api_gateway_simulation.audit.AuditService;
import com.prasanth.api_gateway_simulation.audit.RequestAudit;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogController {
    private final AuditService auditService;

    @GetMapping
    public List<RequestAudit> getAllLogs(){
        return auditService.getAllLogs();
    }
    @GetMapping("/count")
    public long getRequestCount(){
        return auditService.getTotalRequests();
    }
}
