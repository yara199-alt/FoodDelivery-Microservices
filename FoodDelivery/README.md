# Food Delivery - Microservices

Two independent Spring Boot services:
- `restaurant-service` on port 8081 owns menu data.
- `orders-service` on port 8082 owns order data and calls Restaurant Service over HTTP to get prices.

## Requirements
- JDK 17
- Maven 3.6.3+

## Run
Open two terminals from the repository root.

Terminal 1:
```bash
cd restaurant-service
mvn spring-boot:run
```

Terminal 2:
```bash
cd orders-service
mvn spring-boot:run
```

Keep both running.

## Test
Get a price:
```bash
curl "http://localhost:8081/menu/price?item=pizza"
```
Expected: `120.0`

Create an order:
```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=pizza"
```
Expected: `Order for pizza costs 120.0 EGP`

Unknown item:
```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=pasta"
```
Expected: `Error: not on the menu`

## Push to GitHub
Create an empty GitHub repository, then run these commands from this folder:
```bash
git init
git add .
git commit -m "Implement food delivery microservices"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the remote URL with your own repository URL.

## Notes
This is a lab-sized demonstration of Microservices Architecture. Each service can be built and deployed independently and owns its own data. Orders can be scaled separately from Restaurant. The sample uses in-memory `Map` and `List`; a production system should give each service its own database.
