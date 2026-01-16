# Distributed Document Search Service

A prototype of a distributed, multi-tenant document search service designed to demonstrate
enterprise-grade architectural thinking, scalability, and production readiness.

## Key Features
- Multi-tenant document indexing and search
- Elasticsearch-backed full-text search
- Redis integration for caching and rate limiting
- Docker Compose based setup
- Health checks for operational readiness

## Architecture Overview

Client -> Spring Boot API -> Elasticsearch
                     -> Redis

## Tech Stack
- Java 17
- Spring Boot 3
- Elasticsearch 8
- Redis 7
- Docker Compose

## Running the Application

```bash
docker compose down -v
docker compose up --build
```

Health Check:
http://localhost:8080/actuator/health

## API Endpoints
- POST /documents
- GET /documents/search?q=
- GET /documents/{id}
- DELETE /documents/{id}
- GET /actuator/health

## Multi-Tenancy
Tenant isolation is achieved using the `X-Tenant-Id` request header.

## AI Tool Usage
AI tools were used for design brainstorming, troubleshooting, and documentation assistance.
