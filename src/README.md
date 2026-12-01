# Hotel Room Booking System (Java OOP Mini Project)

## Project overview
A menu-driven console application to manage hotel rooms, customers and reservations.

## Features
- View available rooms and all rooms
- Book a room using customer details
- Cancel a booking using its booking ID
- Display one booking or all booking records
- Calculate cost using room type and number of days

## Room prices (sample values)
| Room type | Price per night |
|---|---:|
| Single | Rs. 1,000 |
| Double | Rs. 1,800 |
| Deluxe | Rs. 2,500 |
| Suite | Rs. 4,000 |

These are sample project prices and can be changed in the relevant room class.

## OOP concepts used
- **Encapsulation:** fields are private and accessed through methods.
- **Inheritance:** SingleRoom, DoubleRoom, DeluxeRoom and SuiteRoom extend Room.
- **Polymorphism:** each room type overrides `getRoomType()` and `getPricePerNight()`.
- **Abstraction:** Room is an abstract class.
- **Data management:** ArrayList stores rooms and booking records.

## Requirements
- JDK 8 or later
- VS Code / IntelliJ IDEA / Eclipse (any Java IDE)

## Run using terminal
Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
```

## Important note
This is an academic mini project. Data is stored in memory using ArrayList, so records reset when the program is closed. Database/file storage can be added as an extension.
