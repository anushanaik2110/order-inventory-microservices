# order-inventory-microservices-assignment

Maven multi-module project with two Spring Boot microservices: Inventory Service and Order Service.

## How to run

1. Build the project:

```bash
mvn clean install
```
2. Start Inventory Service (port 8081):

```bash
cd inventory-service
mvn spring-boot:run
```

3. Start Order Service (port 8080):

```bash
cd order-service
mvn spring-boot:run
```

## APIs

### Inventory Service (port 8081)

- `GET /inventory/{productId}` - returns inventory batches sorted by expiry date
- `POST /inventory/update` - updates inventory after an order. Request body example:

```json
{
  "productId": 1,
  "lines": [
    { "batchCode": null, "quantity": 5 }
  ]
}
```

### Order Service (port 8080)

- `POST /order` - places an order and updates inventory. Request body example:

```json
{
  "lines": [
    { "productId": 1, "quantity": 5 }
  ]
}
```

## Tests

Run tests from project root:

```bash
mvn test
```

## Notes

- Factory Pattern is implemented in Inventory Service (`InventoryStrategyFactory` & `InventoryStrategy`).
- DTOs between services are kept simple and compatible — for a real project consider a shared DTO module.
- Lombok reduces boilerplate; make sure IDE has Lombok plugin enabled.
