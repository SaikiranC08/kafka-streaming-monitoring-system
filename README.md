# Kafka Data Streaming & Monitoring Pipeline

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-000?style=for-the-badge&logo=apachekafka)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![React](https://img.shields.io/badge/react-%2320232a.svg?style=for-the-badge&logo=react&logoColor=%2361DAFB)
![Prometheus](https://img.shields.io/badge/Prometheus-E6522C?style=for-the-badge&logo=Prometheus&logoColor=white)
![Grafana](https://img.shields.io/badge/grafana-%23F46800.svg?style=for-the-badge&logo=grafana&logoColor=white)

This project demonstrates a real-time data streaming pipeline using **Apache Kafka**, **Spring Boot**, and **React**. It incorporates a complete monitoring stack using **Prometheus**, **Grafana**, and **Kafdrop**.

## 📌 Architecture Overview

The system consists of the following components:

1. **ProducerServiceApplication** (Spring Boot)
   - Provides REST endpoints (`/api/events/buy`, `/api/events/confirm`, `/api/events/cancel`) for the frontend to record user actions.
   - Pushes these events (`PurchaseEvent`) as JSON messages to the Kafka topic named `purchase`.
   - Exposes custom metrics (`buy_click_total`, `confirm_total`, `cancel_total`) via Micrometer.

2. **ConsumerServiceApplication** (Spring Boot)
   - Listens to the `purchase` Kafka topic (Consumer Group: `consumer-group-1`).
   - Parses the incoming messages and increments specific Prometheus counters (`buy_total`, `confirm_total`, `cancel_total`) based on the event type.
   - Exposes these metrics on port `8081` via `/actuator/prometheus`.

3. **LandingPage** (React + Vite)
   - A modern React frontend that interacts with the `ProducerServiceApplication` to trigger the events.

4. **Docker Infrastructure** (`docker/docker-compose.yml`)
   - **Kafka & Zookeeper**: The core message broker for streaming data.
   - **Kafdrop**: A web UI for viewing Kafka topics and browsing consumer groups.
   - **Prometheus**: Scrapes metrics from the ConsumerServiceApplication.
   - **Grafana**: Visualizes the metrics collected by Prometheus.

---

## 🚀 Getting Started

### 1. Start the Infrastructure (Docker)

Navigate to the `docker` directory and spin up the containers:

```bash
cd docker
docker-compose up -d
```

This will start:
- **Zookeeper**: `localhost:2181`
- **Kafka**: `localhost:9092`
- **Kafdrop (Kafka UI)**: [http://localhost:9000](http://localhost:9000)
- **Prometheus**: [http://localhost:9090](http://localhost:9090)
- **Grafana**: [http://localhost:3000](http://localhost:3000)

### 2. Run the Applications

You will need JDK 21 and Node.js installed.

**Producer Service:**
```bash
cd ProducerServiceApplication
./gradlew bootRun
```

**Consumer Service:**
```bash
cd ConsumerServiceApplication/app
./gradlew bootRun
```
*Note: The Consumer service runs on port `8081`.*

**Landing Page (Frontend):**
```bash
cd LandingPage
npm install
npm run dev
```

---

## 📊 Monitoring & Observability

This project includes a fully configured monitoring stack:

- **Kafka Monitoring (Kafdrop)**  
  Visit [http://localhost:9000](http://localhost:9000) to inspect the `purchase` topic, view partitions, and read the raw JSON messages flowing through the system.

- **Metrics Collection (Prometheus)**  
  Prometheus is configured (via `docker/prometheus.yml`) to scrape the consumer service metrics every 5 seconds at `host.docker.internal:8081/actuator/prometheus`.  
  Access the Prometheus UI at [http://localhost:9090](http://localhost:9090).

- **Data Visualization (Grafana)**  
  Access Grafana at [http://localhost:3000](http://localhost:3000). You can configure Prometheus as a data source (`http://prometheus:9090`) and create dashboards using the custom metrics:
  - `buy_total`
  - `confirm_total`
  - `cancel_total`

---

## 🛠 Required Technologies
- Java 21
- Spring Boot 3.x
- Apache Kafka
- React & Vite (Node.js)
- Docker & Docker Compose
- Prometheus & Grafana (Micrometer)
