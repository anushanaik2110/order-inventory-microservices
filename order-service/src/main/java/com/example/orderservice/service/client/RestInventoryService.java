package com.example.orderservice.service.client;

import com.example.inventoryservice.dto.UpdateInventoryRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.example.orderservice.dto.PlaceOrderRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Component
public class RestInventoryService implements InventoryService{
    private final RestTemplate restTemplate;
    private final String inventoryBaseUrl;

    public RestInventoryService(RestTemplate restTemplate, @Value("${inventory.service.url}") String inventoryBaseUrl) {
        this.restTemplate = restTemplate;
        this.inventoryBaseUrl = inventoryBaseUrl;
    }

    @Override
    public void updateInventory(PlaceOrderRequest request) {
        String url = inventoryBaseUrl + "/inventory/update";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        //  Group order lines by productId
        Map<Long, List<UpdateInventoryRequest.OrderLine>> groupedByProduct =
                request.getLines().stream()
                        .collect(Collectors.groupingBy(
                                PlaceOrderRequest.OrderLineDto::getProductId,
                                Collectors.mapping(
                                        line -> new UpdateInventoryRequest.OrderLine(line.getBatchCode(), line.getQuantity()),
                                        Collectors.toList()
                                )
                        ));

        //  For each product, send one update request to Inventory Service
        groupedByProduct.forEach((productId, lines) -> {
            UpdateInventoryRequest updateRequest = new UpdateInventoryRequest(productId, lines);
            HttpEntity<UpdateInventoryRequest> entity = new HttpEntity<>(updateRequest, headers);
            try {
                restTemplate.postForEntity(url, entity, Void.class);
            } catch (Exception e) {
                System.err.println("Failed to update inventory for product " + productId + ": " + e.getMessage());
            }
        });
    }


}
