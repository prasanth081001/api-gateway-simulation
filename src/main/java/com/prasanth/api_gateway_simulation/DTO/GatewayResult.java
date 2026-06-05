package com.prasanth.api_gateway_simulation.DTO;

import java.time.LocalDateTime;

public class GatewayResult {
    private String serviceName;
    private String responseMessage;
    private LocalDateTime responseTime;

    public GatewayResult() {
    }

    public GatewayResult(String serviceName,
                         String responseMessage,
                         LocalDateTime responseTime) {

        this.serviceName = serviceName;
        this.responseMessage = responseMessage;
        this.responseTime = responseTime;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public LocalDateTime getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(LocalDateTime responseTime) {
        this.responseTime = responseTime;
    }
}
