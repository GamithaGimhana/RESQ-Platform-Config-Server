# RESQ — Spring Cloud Config Server (`resq-config-server`)

## Student & Assessment Details
- **Student Name:** H.V.Gamitha Gimhana Jayasanka
- **Student ID / Number:** 241711007
- **Slack Handle:** Gamitha Gimhana
- **GCP Project ID:** `resq-enterprise-cloud-01`
- **Course:** ITS 2130 — Enterprise Cloud Architecture

---

## 1. Project Description
`resq-config-server` is the centralized, externalized configuration repository for the entire RESQ microservices platform. It manages environment-specific properties, database connection configurations (Cloud SQL MySQL, Centralized MongoDB), rate limits, circuit breaker thresholds, and routing tables across all environments (local and production on GCP).

---

## 2. Technology Stack
- **Runtime:** Java 25 / 21 LTS
- **Framework:** Spring Boot 3.3.5, Spring Cloud 2023.0.3 (Spring Cloud Config Server)
- **Service Discovery Client:** Netflix Eureka Client
- **Process Management:** PM2 on GCP Compute Engine Multi-Zone MIG
- **Monitoring & Health Checks:** Spring Boot Actuator (`/actuator/health`, `/actuator/info`)

---

## 3. Managed Configurations
| Service Target | Configuration File Path | Key Managed Settings |
|---|---|---|
| **Global Platform** | `classpath:/config-repo/application.yml` | Logging patterns, global Eureka intervals, actuator exposure |
| **Incident Service** | `classpath:/config-repo/incident-service.yml` | Cloud SQL MySQL Hikari pool, JPA, Flyway, Resilience4j |
| **Response Service** | `classpath:/config-repo/response-service.yml` | Centralized VPC MongoDB connection URI, index creation |
| **Evidence Service** | `classpath:/config-repo/evidence-service.yml` | Centralized MongoDB URI, GCS bucket settings, Firestore settings |
| **API Gateway** | `classpath:/config-repo/api-gateway.yml` | Gateway routes, JWT secret, CORS policies |

---

## 4. Setup & Getting Started

### Local Development
```bash
# Compile and run
mvn clean spring-boot:run

# Or package and execute JAR
mvn clean package -DskipTests
java -jar target/resq-config-server-1.0.0.jar
```

### Access Endpoints
- **Service Root / Config Check:** `http://localhost:8888/incident-service/default`
- **Health Endpoint:** `http://localhost:8888/actuator/health`

---

## 5. Production Deployment on GCP Compute Engine (PM2)
```bash
# Start with PM2
pm2 start /opt/resq/apps/resq-config-server-1.0.0.jar --name "resq-config-server" -- -Dspring.profiles.active=native,production

# Persist across reboots
pm2 save
pm2 startup systemd
```
