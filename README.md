Order Processing Microservices

Simple event-driven microservices project using Spring Boot, Kafka, and Docker.

What it does

    Create orders via REST API

    Store orders in PostgreSQL

    Publish order-created event to Kafka

    Inventory & Notification services consume the event

Tech Stack

    Java 17

    Spring Boot

    Apache Kafka

    PostgreSQL

    Redis

    Docker

Services

    orderservice – creates orders and publishes events

    inventoryservice – consumes events (inventory updates)

    notificationservice – consumes events and stores logs

    kafka + zookeeper – messaging

    postgres – database

    redis – caching

Run the project

Build jars (run inside each service):

    mvn clean package -DskipTests

Start everything:

    docker-compose up --build

Test

Create an order:

    curl -X POST http://localhost:8080/orders \
    -H "Content-Type: application/json" \
    -d '{"item":"pen","quantity":5}'
Verify

Check DB (PostgreSQL):

SELECT * FROM orders;

Check Kafka:

docker exec -it <kafka-container> \
kafka-console-consumer \
--bootstrap-server kafka:9092 \
--topic order-created \
--from-beginning