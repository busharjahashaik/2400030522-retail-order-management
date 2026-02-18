package com.example.retailorder.service;

import com.example.retailorder.model.Order;
import com.example.retailorder.repository.OrderRepository;
import com.example.retailorder.dto.SalesReportDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public SalesReportDto getSalesReport(LocalDateTime from,
                                         LocalDateTime to) {

        List<Order> orders =
                orderRepository.findByOrderDateBetween(from, to);

        SalesReportDto dto = new SalesReportDto();

        dto.setFromDate(from.toString());
        dto.setToDate(to.toString());

        int totalOrders = orders.size();
        dto.setTotalOrders(totalOrders);

        double totalRevenue = orders.stream()
                .mapToDouble(o -> o.getTotalAmount().doubleValue())
                .sum();

        dto.setTotalRevenue(totalRevenue);

        dto.setAverageOrderValue(
                totalOrders == 0 ? 0 : totalRevenue / totalOrders);

        return dto;
    }
}