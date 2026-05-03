# 🔔 Notification Service — Complete Setup Guide

A Spring Boot-based microservice for managing and sending notifications in a banking system.

![Java](https://img.shields.io/badge/Java-17-blue) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen) ![MySQL](https://img.shields.io/badge/MySQL-8.0-orange) ![Kubernetes](https://img.shields.io/badge/Kubernetes-Minikube-purple)

---

## 📋 Table of Contents

- [1. Local Setup](#1-local-setup-run-without-docker)
- [2. Docker Setup](#2-docker-setup)
- [3. Docker Compose (App + MySQL)](#3-docker-compose-app--mysql)
- [4. Kubernetes (Minikube)](#4-kubernetes-minikube)
- [Complete Flow — Quick Run](#-complete-flow--quick-run)
- [Swagger UI & Health Checks](#-swagger-ui--health-checks)
- [API Endpoints](#-api-endpoints)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)

---

## 1. Local Setup (Run Without Docker)

### Start Application

```bash
mvn clean package -DskipTests
java -jar target/notification-service-0.0.1-SNAPSHOT.jar
```

### Test API

```bash
curl http://localhost:8084/notifications
```

### Stop Application

Press `Ctrl + C`

---

## 2. Docker Setup

### Build & Run

```bash
mvn clean package -DskipTests
docker build -t notification-service .
docker run -p 8084:8084 notification-service
```

### Test

```bash
curl http://localhost:8084/notifications
```

### Stop Container

```bash
docker ps
docker stop <container_id>
```

---

## 3. Docker Compose (App + MySQL)

### Start Services

```bash
docker-compose up --build
```

### Test

```bash
curl http://localhost:8084/notifications
```

### Stop Services

```bash
docker-compose down
```

---

## 4. Kubernetes (Minikube)

### Start Minikube

```bash
minikube start --driver=docker
```

### Connect Docker to Minikube (Windows only)

```powershell
minikube -p minikube docker-env | Invoke-Expression
```

### Build Image Inside Minikube

```bash
docker build -t notification-service .
```

### Deploy MySQL

```bash
kubectl apply -f mysql-deployment.yaml
kubectl apply -f mysql-service.yaml
```

### Deploy Notification Service

```bash
kubectl apply -f notification-deployment.yaml
kubectl apply -f notification-service.yaml
```

### Verify

```bash
kubectl get pods
kubectl get svc
```

### Access Application

**Option 1 — Recommended**

```bash
minikube service notification-service
```

**Option 2 — Using IP**

```bash
minikube ip
curl http://<minikube-ip>:30007/notifications
```

### View Logs

```bash
kubectl logs <notification-pod-name>
```

### Restart Pod (if needed)

```bash
kubectl delete pod <notification-pod-name>
```

### Stop All Kubernetes Resources

```bash
kubectl delete -f notification-deployment.yaml
kubectl delete -f notification-service.yaml
kubectl delete -f mysql-deployment.yaml
kubectl delete -f mysql-service.yaml
```

### Stop Minikube

```bash
minikube stop
```

---

## ⚡ Complete Flow — Quick Run

| Step | Action |
|------|--------|
| 1 | Build the JAR |
| 2 | Build Docker image |
| 3 | Start with Docker Compose |
| 4 | Start Minikube |
| 5 | Point Docker to Minikube (Windows) |
| 6 | Build image inside Minikube |
| 7 | Deploy MySQL & Notification Service |
| 8 | Access the service |

```bash
# Step 1: Build the JAR
mvn clean package -DskipTests

# Step 2: Build Docker image
docker build -t notification-service .

# Step 3: Start with Docker Compose
docker-compose up --build

# Step 4: Start Minikube
minikube start --driver=docker

# Step 5: Point Docker to Minikube (Windows)
minikube -p minikube docker-env | Invoke-Expression

# Step 6: Build image inside Minikube
docker build -t notification-service .

# Step 7: Deploy MySQL & Notification Service
kubectl apply -f mysql-deployment.yaml
kubectl apply -f mysql-service.yaml
kubectl apply -f notification-deployment.yaml
kubectl apply -f notification-service.yaml

# Step 8: Access the service
minikube service notification-service
```

---

## 📄 Swagger UI & Health Checks

### Swagger UI

```
http://localhost:8084/swagger-ui/index.html
```

### Spring Boot Actuator Endpoints

| Endpoint | URL |
|----------|-----|
| Health   | `http://localhost:8084/actuator/health` |
| Info     | `http://localhost:8084/actuator/info` |
| Metrics  | `http://localhost:8084/actuator/metrics` |

---

## 🌐 API Endpoints

### `POST /notifications` — Send a Notification

```bash
curl -X POST http://localhost:8084/notifications \
  -H "Content-Type: application/json" \
  -d '{
    "message": "Your notification message",
    "type": "EMAIL/SMS/PUSH"
  }'
```

**Request Body:**

```json
{
  "message": "Your notification message",
  "type": "EMAIL/SMS/PUSH"
}
```

### `GET /notifications` — Fetch All Notifications

```bash
curl http://localhost:8084/notifications
```

**Response:** List of notification objects.

---

## 🛠 Technology Stack

| Technology | Version / Detail |
|------------|-----------------|
| Java | 17 |
| Spring Boot | 3.2.5 |
| Spring Web | Included |
| Spring Data JPA | Included |
| Spring Boot Actuator | Included |
| MySQL | 8.0 |
| Swagger / OpenAPI | 3 |
| Lombok | Included |
| Build Tool | Maven |

### Database Configuration

| Property | Value |
|----------|-------|
| Database Name | `notification_db` |
| Port | `3306` |
| Username | `root` |
| Password (Docker Compose) | `root` |
| Password (Local) | `123456` |

---

## 📁 Project Structure

```
notification-service/
├── src/
│   └── main/
│       ├── java/com/bank/notification_service/
│       │   ├── NotificationServiceApplication.java
│       │   ├── config/
│       │   ├── controller/
│       │   │   └── NotificationController.java
│       │   ├── dto/
│       │   ├── exception/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           └── application.yaml
├── Dockerfile
├── docker-compose.yml
├── mysql-deployment.yaml
├── mysql-service.yaml
├── notification-deployment.yaml
├── notification-service.yaml
├── pom.xml
└── README.md
```