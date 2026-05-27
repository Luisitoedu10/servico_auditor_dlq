package com.trabalho.arquitetura.core.domain.bo;

public class OrderItemBo {
    private Integer sku;
    private Integer amount;

    public OrderItemBo() {
    }

    public OrderItemBo(Integer sku, Integer amount) {
        this.sku = sku;
        this.amount = amount;
    }

    public Integer getSku() {
        return sku;
    }

    public void setSku(Integer sku) {
        this.sku = sku;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
