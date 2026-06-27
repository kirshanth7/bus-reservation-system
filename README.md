# Java Bus Reservation System v2.0

## Features Implemented (All 9 Enhancements)

| # | Enhancement | Status |
|---|------------|--------|
| 1 | Booking number, driver name, to, from, duration | ✅ |
| 2 | Cancellation with confirmation email | ✅ |
| 3 | Add new bus from menu (option 6) | ✅ |
| 4 | Display available seats by selecting date | ✅ |
| 5 | Full error handling + input validation | ✅ |
| 6 | Passenger class with name, phone, email, age, gender | ✅ |
| 7 | Confirmation & cancellation email (simulated) | ✅ |
| 8 | Seat map with Window / Aisle / Middle types | ✅ |
| 9 | SQLite database instead of ArrayList | ✅ |

---

## Project Structure

```
BusReservation/
├── pom.xml
└── src/main/java/bus/
    ├── Main.java                    ← Entry point + menu
    ├── model/
    │   ├── Bus.java                 ← Bus entity
    │   ├── Passenger.java           ← Passenger entity
    │   ├── Seat.java                ← Seat with type & status
    │   └── Booking.java             ← Booking with ticket print
    ├── db/
    │   ├── DBConnection.java        ← SQLite connection & table init
    │   ├── BusDAO.java              ← Bus CRUD operations
    │   └── BookingDAO.java          ← Booking CRUD operations
    ├── service/
    │   ├── ReservationService.java  ← Book / Cancel / Search / View
    │   └── BusService.java          ← Add / View buses
    └── util/
        ├── InputValidator.java      ← Validated input helpers
        └── EmailService.java        ← Email confirmation (simulated)
```

---

## How to Run

### Option 1 – IntelliJ IDEA (Recommended)
1. Open IntelliJ → **File → Open** → select this folder
2. IntelliJ detects `pom.xml` automatically → click **Load Maven Project**
3. Wait for Maven to download `sqlite-jdbc` dependency
4. Open `src/main/java/bus/Main.java`
5. Click the green ▶ button next to `main()`

### Option 2 – Command Line (Maven)
```bash
mvn clean package
java -jar target/bus-reservation-system-2.0-jar-with-dependencies.jar
```

### Option 3 – Command Line (Manual compile)
```bash
# Download sqlite-jdbc-3.45.1.0.jar and place in lib/
javac -cp lib/sqlite-jdbc.jar -d out $(find src -name "*.java")
java -cp out:lib/sqlite-jdbc.jar bus.Main
```

---

## Sample Menu Flow

```
╔══════════════════════════════════════╗
║   JAVA BUS RESERVATION SYSTEM  v2.0 ║
╚══════════════════════════════════════╝

┌─────────────────────────────────┐
│            MAIN MENU            │
├─────────────────────────────────┤
│  1. View All Buses               │
│  2. Book a Ticket                │
│  3. Cancel Booking               │
│  4. Search Booking               │
│  5. View All Bookings            │
│  6. Add New Bus                  │
│  7. Check Seats by Date          │
│  0. Exit                         │
└─────────────────────────────────┘
```

---

## Database

- SQLite file `bus_reservation.db` is auto-created on first run
- 5 sample buses are seeded automatically (Chennai ↔ Coimbatore, Madurai, Bangalore)
- Tables: `buses`, `bookings`, `seats`

---

## Real Email (Optional)
To enable actual email sending, replace `EmailService.java` body with:
```java
// Add jakarta.mail dependency in pom.xml, then:
Properties props = new Properties();
props.put("mail.smtp.host", "smtp.gmail.com");
props.put("mail.smtp.port", "587");
props.put("mail.smtp.auth", "true");
props.put("mail.smtp.starttls.enable", "true");
Session session = Session.getInstance(props, new Authenticator() {
    protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication("your@gmail.com", "app-password");
    }
});
Message msg = new MimeMessage(session);
msg.setFrom(new InternetAddress("your@gmail.com"));
msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
msg.setSubject(subject);
msg.setText(body);
Transport.send(msg);
```
