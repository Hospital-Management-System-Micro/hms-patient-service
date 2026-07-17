# hms-patient-service

Patient Management and Demographics.

## Entity Relationship Diagram (Local Domain)

```mermaid
erDiagram
    PATIENT ||--o{ INSURANCE : has
```

## Setup Instructions
1. Navigate to this directory.
2. Run `mvn clean install`.
3. Start via `mvn spring-boot:run` or docker-compose.
