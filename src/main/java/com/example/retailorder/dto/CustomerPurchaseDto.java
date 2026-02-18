package com.example.retailorder.dto;

import java.math.BigDecimal;

public class CustomerPurchaseDto {

    private Long customerId;
    private String customerName;
    private Long totalOrders;
    private BigDecimal totalSpent;

    public CustomerPurchaseDto() {
    }

    public CustomerPurchaseDto(Long customerId, String customerName,
                               Long totalOrders, BigDecimal totalSpent) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.totalOrders = totalOrders;
        this.totalSpent = totalSpent;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }
}