package com.example.orderservice.service;

import com.example.inventoryservice.dto.UpdateInventoryRequest;
import com.example.orderservice.dto.PlaceOrderRequest;
import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderLine;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.client.InventoryService;
import com.example.orderservice.service.client.InventoryServiceFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

  private final OrderRepository orderRepository;
  private final InventoryServiceFactory inventoryServiceFactory;

  public OrderService(
      OrderRepository orderRepository, InventoryServiceFactory inventoryServiceFactory) {
    this.orderRepository = orderRepository;
    this.inventoryServiceFactory = inventoryServiceFactory;
  }

  @Transactional
  public Order placeOrder(PlaceOrderRequest request) {
    if (request.getLines() == null || request.getLines().isEmpty()) {
      throw new IllegalArgumentException("Order lines cannot be null or empty");
    }

    // Get inventory service from factory
    InventoryService inventoryService = inventoryServiceFactory.getInventoryService("REST");
    inventoryService.updateInventory(request);

    Order order =
        Order.builder()
            .createdAt(LocalDateTime.now())
            .lines(
                request.getLines().stream()
                    .map(
                        l ->
                            OrderLine.builder()
                                .productId(l.getProductId())
                                .quantity(l.getQuantity())
                                .batchCode(l.getBatchCode())
                                .build())
                    .collect(Collectors.toList()))
            .build();

    return orderRepository.save(order);
  }
}
