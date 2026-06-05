package com.prasanth.api_gateway_simulation.audit;

import com.prasanth.api_gateway_simulation.Repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditRepository auditRepository;

    public void saveLog(String requestPath,String httpMethod,Integer responseStatus){
        RequestAudit audit=new RequestAudit();
        audit.setRequestPath(requestPath);
        audit.setHttpMethod(httpMethod);
        audit.setRequestTime(LocalDateTime.now());
        audit.setResponseStatus(responseStatus);
        auditRepository.save(audit);
    }
    public List<RequestAudit> getAllLogs(){
        return auditRepository.findAll();
    }
    public Long getTotalRequests(){
        return auditRepository.count();
    }
}
