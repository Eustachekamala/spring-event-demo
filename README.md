# Spring Event Demo

A demo project showcasing the use of custom events and listeners in a Spring Boot application. This project demonstrates how to create, publish, and handle events to decouple business logic and enable extensibility.

## Features
- Custom event creation (OrderCreatedEvent)
- Multiple event listeners (Email notification, high-value order detection, logging)
- Event publishing from service layer
- Configurable event handling

## Technologies Used
- Java
- Spring Boot
- Maven

## Project Structure
- `Controller/OrderController.java`: REST controller for order operations
- `Services/OrderService.java`: Business logic and event publishing
- `Events/OrderCreattedEvent.java`: Custom event definition
- `Listeners/EmailNotificationListener.java`: Sends email notifications on order creation
- `Listeners/HighValueOrderListener.java`: Handles high-value orders
- `Listeners/LogOrderDetailsListener.java`: Logs order details
- `Config/EventConfig.java`: Event configuration

## Getting Started

### Prerequisites
- Java 17+
- Maven

### Build and Run
```bash
mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

### Example Usage
Send a POST request to create an order:
```bash
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d '{"customerName": "John Doe", "amount": 150.0}'
```
This will trigger the custom event and invoke all registered listeners.

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
This project is licensed under the MIT License.

