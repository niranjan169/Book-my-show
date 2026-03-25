# Book My Ticket

A production-grade, scalable Movie TicketBooking System implemented in pure Java without external frameworks. The project demonstrates strong object-oriented design principles, clean architecture, thread safety, and standard GoF design patterns.

## Features

- **Movie & Theatre Management**: Browse available movies, theatres, and specific shows.
- **Seat Locking Mechanism**: Temporary locks to prevent double-booking during checkout. Includes automatic lock expiration.
- **Waitlist System**: Waitlist functionality for popular shows using Observers to notify users when seats free up.
- **Payment Processing**: Idempotent mechanisms ensuring consistency across payment transitions. Includes multiple strategies.
- **Design Patterns applied**: Strategy (pricing models), Factory (payments), Observer (notifications), and Singleton (system managers).
- **Concurrency Control**: Ensures thread-safe transactions during high-demand booking scenarios.

## Project Architecture

```
Book my ticket/
├─ enums/
│   ├─ SeatStatus.java
│   ├─ SeatType.java
│   └─ PaymentStatus.java
├─ model/
│   ├─ Booking.java
│   ├─ Show.java
│   ├─ Seat.java
│   ├─ ShowSeat.java
│   └─ User.java
├─ patterns/
│   ├─ factory/
│   │   └─ PaymentFactory.java
│   ├─ observer/
│   │   └─ EmailNotification.java
│   └─ strategy/
│       └─ WeekendPricingStrategy.java
├─ service/
│   ├─ PaymentService.java
│   ├─ SearchService.java
│   └─ WaitlistService.java
├─ util/
│   └─ SeatLockProvider.java
├─ Main.java (if available)
├─ LICENSE
└─ README.md
```

## Build & Run

1. Ensure you have JDK 11+ installed.
2. Compile the source logic:
   ```bash
   javac -d out $(find . -name "*.java")
   ```
3. Run the application:
   ```bash
   java -cp out Main
   ```

## Contributing
Follow standard coding guidelines. Open issues or Pull Requests directly.

## License
Licensed under the [MIT License](LICENSE).
