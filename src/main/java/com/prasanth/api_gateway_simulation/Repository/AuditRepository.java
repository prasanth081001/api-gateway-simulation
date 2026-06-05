package com.prasanth.api_gateway_simulation.Repository;

import com.prasanth.api_gateway_simulation.audit.RequestAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRepository extends JpaRepository<RequestAudit,Long> {
}
