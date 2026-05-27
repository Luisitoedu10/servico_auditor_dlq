package com.trabalho.arquitetura.infrastructure.adapters.in.messaging.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ErroDto {
    private String zipCode;
    private String customerId;
    private List<OrderItemDto> orderItems;
    private String origin;
    private LocalDateTime occurredAt;

    public ErroDto() {
    }

    public ErroDto(String zipCode, String customerId, 
                          List<OrderItemDto> orderItems, String origin, LocalDateTime occurredAt) {
        this.zipCode = zipCode;
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.origin = origin;
        this.occurredAt = occurredAt;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }
}
