# Charter Rewards Program API

## Overview
The Rewards Program API is a Spring Boot application that calculates reward points earned by customers based on their transaction history over the last three months.

### Reward Calculation Rules
- No points for purchases up to $50.
- 1 point for every dollar spent over $50 up to $100.
- 2 points for every dollar spent over $100.

## Technology Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5
- Mockito

## Project Structure

```text
src
├── main
│   ├── java
│   └── resources
└── test
```

## API Endpoint

## Sample SQL Data

```sql
INSERT INTO customer (name) VALUES ('Aishwarya');

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 20, CURRENT_DATE - 20);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 70, CURRENT_DATE - 30);

-- ✅ High value → (180-100)*2 + 50 = 210 points
INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 120, CURRENT_DATE - 25);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 50, CURRENT_DATE - 60);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 280, CURRENT_DATE - 90);
```


### Get Rewards

```http
GET /api/rewards/{customerId}
```

### Sample Response

```json
{
  "customerId": 101,
  "customerName": "Aishwarya",
  "monthlyRewards": {
    "APRIL": 90,
    "MAY": 30,
    "JUNE": 150
  },
  "totalRewards": 270
}
```
## Error Handling

### Customer Not Found

If the requested customer does not exist, the API returns a 404 Not Found response.

Request:

GET /api/rewards/999

Response:

```json
{
  "message": "Customer not found with id: 999",
  "status": 404,
  "timestamp": "2026-06-11T18:30:45"
}
```

HTTP Status: 404 NOT FOUND


## H2 Console

```text
http://localhost:8080/h2-console
```

## Author
Aishwarya Chougule

