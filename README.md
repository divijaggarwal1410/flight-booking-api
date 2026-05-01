# Flight Booking API

Simple Spring Boot API for booking flights with in-memory storage.

---

## Features
- Create flights
- Book seats
- Prevent overbooking
- Thread-safe booking
- Proper error handling

---

## Run

mvn spring-boot:run

---

## API

POST /flights?flightNumber=AI101&capacity=2  
POST /flights/AI101/book  

---

## AI Prompts

(Include all prompts listed above)

---

## Manual Improvements (Step 2)

- Added validation for inputs
- Improved exception handling
- Added unit tests
- Strengthened service layer separation
- Ensured thread safety

---

## Known Limitations

- No persistence layer
- No booking entity tracking
- No idempotency handling
- No observability/logging
- No integration tests

---

## Future Improvements

- Add database (PostgreSQL)
- Add integration tests
- Add booking entity model
- Add Swagger documentation
