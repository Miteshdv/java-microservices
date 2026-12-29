# Microservice Greetings UI

Start the Config Server, Eureka, `service`, `event-client`, `kafka-client`, and the gateway. Start the local Kafka broker and create the `greetings` topic. Verify that `SERVICE`, `EVENT-CLIENT`, and `KAFKA-CLIENT` are `UP` in the [Eureka dashboard](http://localhost:8761).

From the repository root, serve the static page on the port expected by the gateway:

```powershell
python -m http.server 8020 --bind 127.0.0.1 --directory .\ui
```

Open [http://localhost:8080](http://localhost:8080), not port `8020`, so the page's POST requests go through the gateway.

- **Trigger Spring event** calls `POST /greetings` and displays the backend greeting. The local event is logged in the `event-client` terminal.
- **Send to Kafka** calls `POST /kafka/greetings` with the entered text. The page reports when Kafka acknowledges the publish; check the `service` terminal to confirm consumption.
