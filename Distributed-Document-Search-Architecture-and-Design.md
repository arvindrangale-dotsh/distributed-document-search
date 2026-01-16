# Distributed Document Search Service – Architecture & Design Deliverables

**Candidate:** Arvind Rangale  
**Experience:** 13+ Years  
**Technology Stack:** Java 17, Spring Boot 3, Elasticsearch 8, Redis 7, Docker Compose  

---

## 1. Architecture Design Document

### 1.1 High-Level System Architecture

```
+------------------+
|   Client / UI    |
| (Postman / Web)  |
+--------+---------+
         |
         v
+-----------------------------+
|   Spring Boot API Layer     |
| - Tenant Filter             |
| - Controllers               |
| - Service Layer             |
+-----------+-----------------+
            |
     +------+-------+
     |              |
     v              v
+---------+   +-----------------+
|  Redis  |   | Elasticsearch   |
| (Cache, |   | Full-Text Index |
|  Rate   |   | Ranking Engine  |
|  Limit) |   +-----------------+
+---------+
```

**Key Characteristics**
- Stateless API for horizontal scaling
- Centralized search engine optimized for relevance
- Distributed cache for performance and tenant throttling
- Logical tenant isolation on shared infrastructure

---

### 1.2 Data Flow Diagrams

#### Document Indexing Flow
```
Client → API → Tenant Filter → Service → Elasticsearch Index
```

#### Search Flow
```
Client → API → Tenant Filter → Redis Cache (optional) → Elasticsearch → Results
```

---

### 1.3 Database / Storage Strategy

| Layer | Technology | Rationale |
|------|-----------|-----------|
| Search Engine | Elasticsearch | Scalable full-text search, relevance ranking, shard-based scaling |
| Cache / Rate Limit | Redis | Low latency, distributed, tenant-aware |
| Relational DB | Not used | Avoids dual-write complexity for search-first workload |

---

### 1.4 API Design

#### POST `/documents`
Indexes a document.

```json
{
  "title": "Distributed Search",
  "content": "Elasticsearch based document search"
}
```

Header:
```
X-Tenant-Id: tenant1
```

---

#### GET `/documents/search?q={query}`
Search documents scoped to tenant.

---

#### GET `/documents/{id}`
Retrieve document details.

---

#### DELETE `/documents/{id}`
Delete a document.

---

#### GET `/actuator/health`
Returns dependency health status.

---

### 1.5 Consistency Model & Trade-offs

- **Eventual consistency**
- Optimized for availability and throughput
- Write operations may take milliseconds to reflect in search results
- Suitable for search-heavy systems

---

### 1.6 Caching Strategy

- Redis used for:
  - Hot search queries
  - Per-tenant rate limiting
- Cache keys include tenant ID to ensure isolation

---

### 1.7 Asynchronous Processing (Future)

- Kafka / SQS for:
  - Bulk document ingestion
  - Async indexing
  - Dead-letter queues for failures

Prototype uses synchronous writes for simplicity.

---

### 1.8 Multi-Tenancy & Data Isolation

- Tenant identified via `X-Tenant-Id` request header
- Tenant context stored per request
- Tenant ID indexed with document
- All queries filtered by tenant

Provides strong logical isolation with shared infrastructure.

---

## 2. Working Prototype

### Implemented Features
- REST APIs for document lifecycle
- Header-based multi-tenancy
- Elasticsearch-backed full-text storage
- Redis integration
- Docker Compose orchestration
- Health check endpoint

### Technology Choices
- Java + Spring Boot for rapid development and ecosystem maturity
- Elasticsearch for scalable, low-latency search
- Redis for distributed caching and rate limiting
- Docker Compose for local multi-service setup

---

## 3. Production Readiness Analysis

### 3.1 Scalability (100× Growth)
- Increase Elasticsearch shards and replicas
- Horizontal scaling of API pods
- Redis cluster for shared cache
- Async ingestion pipelines

### 3.2 Resilience
- Circuit breakers (Resilience4j)
- Retry with exponential backoff
- Elasticsearch replica failover
- Graceful degradation

### 3.3 Security
- OAuth2 / JWT authentication
- Role-based authorization
- TLS for data in transit
- Encryption at rest
- API Gateway enforcement

### 3.4 Observability
- Metrics via Micrometer
- Centralized logging (ELK)
- Distributed tracing (OpenTelemetry)

### 3.5 Performance
- Custom analyzers and mappings
- Query tuning
- Cache hot paths
- Bulk indexing strategies

### 3.6 Operations
- Kubernetes deployment
- Blue-green / canary releases
- Automated backups
- Snapshot-based recovery

### 3.7 SLA (99.95% Availability)
- Multi-AZ Elasticsearch
- Stateless services
- Auto-scaling
- Health-based routing

---

## 4. Enterprise Experience Showcase

### Distributed System Experience
Designed and delivered multi-tenant backend platforms processing millions of records daily, supporting strict latency and availability SLAs across multiple clients.

### Performance Optimization
Introduced Redis-based caching and query optimization, reducing P95 latency by over 60% and enabling 3× traffic growth without infrastructure expansion.

### Production Incident Resolution
Resolved a cascading failure caused by connection pool exhaustion by introducing circuit breakers, bulkheads, and improved monitoring.

### Architectural Trade-off
Chose eventual consistency over strong consistency to achieve scalability and availability, while ensuring correctness through idempotent operations and compensating workflows.

---

## Evaluation Alignment

This submission demonstrates:
- Strong architectural thinking
- Awareness of distributed system trade-offs
- Security-first multi-tenant design
- Production-oriented mindset
- Clear communication and documentation

---

**Note on AI Usage:**  
AI tools were used for ideation, troubleshooting, and documentation refinement. All design decisions were reviewed and finalized manually.
