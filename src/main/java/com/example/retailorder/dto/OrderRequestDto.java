package com.example.retailorder.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class OrderRequestDto {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotEmpty(message = "Order items cannot be empty")
    private List<OrderItemRequestDto> items;

    @NotNull(message = "Shipping address is required")
    private String shippingAddress;

    @NotNull(message = "Payment mode is required")
    private String paymentMode;

    public OrderRequestDto() {
    }

    public OrderRequestDto(Long customerId,
                           List<OrderItemRequestDto> items,
                           String shippingAddress,
                           String paymentMode) {
        this.customerId = customerId;
        this.items = items;
        this.shippingAddress = shippingAddress;
        this.paymentMode = paymentMode;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public List<OrderItemRequestDto> getItems() {
        return items;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setItems(List<OrderItemRequestDto> items) {
        this.items = items;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}