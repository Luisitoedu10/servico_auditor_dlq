package com.trabalho.arquitetura.core.domain.bo;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class ErroBo {

    private String errorId;
    private String queueName;
    private String payload;
    private String timestamp;
    private String status;
    private String severity;

    public ErroBo() {}

    public ErroBo(String rawPayload, String queueName, List<OrderItemBo> orderItems) {
        this.errorId = UUID.randomUUID().toString();
        this.queueName = queueName;
        this.payload = rawPayload;
        this.timestamp = Instant.now().toString(); 
        this.status = "PENDING_ANALYSIS";
        this.severity = calcularSeveridade(orderItems);
    }

    private String calcularSeveridade(List<OrderItemBo> orderItems) {

        int totalItems = 0;
        if (orderItems != null) {
            for (OrderItemBo item : orderItems) {
                totalItems += item.getAmount();
            }
        }

        if (totalItems > 100) return "HIGH";
        if (totalItems >= 50) return "MEDIUM";
        return "LOW";
    }
    
    public String getErrorId() { 
        return errorId; 
    }

    public void setErrorId(String errorId) { 
        this.errorId = errorId; 
    }

    public String getQueueName() { 
        return queueName; 
    }
    public void setQueueName(String queueName) { 
        this.queueName = queueName; 
    }

    public String getPayload() { 
        return payload; 
    }
    
    public void setPayload(String payload) { 
        this.payload = payload; 
    }

    public String getTimestamp() { 
        return timestamp; 
    }

    public void setTimestamp(String timestamp) { 
        this.timestamp = timestamp; 
    }

    public String getStatus() { 
        return status; 
    }

    public void setStatus(String status) { 
        this.status = status; 
    }

    public String getSeverity() { 
        return severity; 
    }

    public void setSeverity(String severity) { 
        this.severity = severity; 
    }
}