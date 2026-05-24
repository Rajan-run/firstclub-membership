# FirstClub Membership Service (Spring Boot)

This is a demo backend for a tiered membership program.

## Features
- Membership plans: `MONTHLY`, `QUARTERLY`, `YEARLY`.
- Tier rules: `SILVER`, `GOLD`, `PLATINUM` based on monthly order count/value + cohort.
- User actions:
  - create user
  - get plans + tiers
  - evaluate tier
  - subscribe
  - upgrade/downgrade (plan/tier update)
  - cancel
  - track membership and expiry
- Concurrency-safe updates using thread-safe repository and synchronized subscription updates.

## Run
```bash
cd /Users/aisle/Documents/firstclub
mvn spring-boot:run
```

## API Flow

### 0) Health root
```bash
curl -s http://localhost:8080/
```

### 1) Create user (required before membership actions)
```bash
curl -s -X POST http://localhost:8080/api/users \
  -H 'Content-Type: application/json' \
  -d '{
    "userId":"u1",
    "name":"Aisle User",
    "email":"u1@example.com",
    "cohort":"LOYAL_USERS"
  }'
```

### 2) Get users
```bash
curl -s http://localhost:8080/api/users
```

### 3) Get plans
```bash
curl -s http://localhost:8080/api/catalog/plans
```

### 4) Get tier rules
```bash
curl -s http://localhost:8080/api/catalog/tiers
```

### 5) Evaluate tier for user stats
```bash
curl -s -X POST http://localhost:8080/api/catalog/tiers/evaluate \
  -H 'Content-Type: application/json' \
  -d '{
    "userId":"u1",
    "ordersInMonth":7,
    "totalOrderValueInMonth":9000,
    "cohort":"LOYAL_USERS"
  }'
```

### 6) Subscribe
```bash
curl -s -X POST http://localhost:8080/api/memberships/subscribe \
  -H 'Content-Type: application/json' \
  -d '{
    "userId":"u1",
    "planType":"MONTHLY",
    "tierType":"GOLD"
  }'
```

### 7) Upgrade/Downgrade plan/tier
```bash
curl -s -X PUT http://localhost:8080/api/memberships/u1 \
  -H 'Content-Type: application/json' \
  -d '{
    "planType":"YEARLY",
    "tierType":"PLATINUM"
  }'
```

### 8) Track current membership
```bash
curl -s http://localhost:8080/api/memberships/u1
```

### 9) Cancel membership
```bash
curl -s -X DELETE http://localhost:8080/api/memberships/u1
```
