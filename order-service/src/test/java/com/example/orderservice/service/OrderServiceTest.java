package com.example.orderservice.service;

import com.example.orderservice.dto.PlaceOrderRequest;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.client.InventoryService;
import com.example.orderservice.service.client.InventoryServiceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private OrderRepository orderRepository;

    private InventoryServiceFactory inventoryServiceFactory;

    private InventoryService inventoryService;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        inventoryService = mock(InventoryService.class);

        // Use a "real" factory that always returns our mocked InventoryService
        inventoryServiceFactory = new InventoryServiceFactoryMock(inventoryService);

        orderService = new OrderService(orderRepository, inventoryServiceFactory);
    }

    @Test
    void testPlaceOrder() {
        PlaceOrderRequest request = new PlaceOrderRequest();
        PlaceOrderRequest.OrderLineDto orderLine = new PlaceOrderRequest.OrderLineDto();
        orderLine.setProductId(123L);
        orderLine.setQuantity(2);
        orderLine.setBatchCode("batch-001");
        request.setLines(Collections.singletonList(orderLine));

        doNothing().when(inventoryService).updateInventory(request);

        Order mockOrder = new Order();
        when(orderRepository.save(any(Order.class))).thenReturn(mockOrder);

        Order result = orderService.placeOrder(request);

        assertEquals(mockOrder, result);

        verify(inventoryService).updateInventory(request);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void testPlaceOrderWithEmptyLinesThrowsException() {
        PlaceOrderRequest request = new PlaceOrderRequest();
        request.setLines(Collections.emptyList());

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> orderService.placeOrder(request));

        assertEquals("Order lines cannot be null or empty", exception.getMessage());
    }

    static class InventoryServiceFactoryMock extends InventoryServiceFactory {
        private final InventoryService inventoryService;

        InventoryServiceFactoryMock(InventoryService inventoryService) {
            super(null); // pass null for dependencies
            this.inventoryService = inventoryService;
        }

        @Override
        public InventoryService getInventoryService(String type) {
            return inventoryService;
        }
    }
}
