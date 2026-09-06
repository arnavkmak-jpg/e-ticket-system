package arnav.eticketsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EticketsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EticketsystemApplication.class, args);
	}

}
// arnav.eticket/
//├── controller/
//│   ├── EventController
//│   ├── TicketController
//│   └── UserController
//├── service/
//│   ├── EventService
//│   ├── TicketService
//│   └── UserService
//├── repository/
//│   ├── EventRepository
//│   ├── TicketRepository
//│   └── UserRepository
//├── model/
//│   ├── Event
//│   ├── Ticket
//│   ├── User
//│   └── TicketStatus (enum)
//│   └── EventCategory (enum)
//├── dto/
//│   ├── EventRequest
//│   ├── EventResponse
//│   ├── TicketRequest
//│   ├── TicketResponse
//│   ├── UserRequest
//│   └── UserResponse
//└── exception/
//    ├── GlobalExceptionHandler
//    ├── NotFoundException
//    └── BadRequestException

//User — what do you need to know about a user?
//
//id, name, email (that's genuinely it for a no-auth system)
//
//Event — what does an event listing show you?
//
//id, name, category (enum), venue, date, time, totalSeats, availableSeats, price
//
//Ticket — what's on a physical ticket?
//
//id, bookingReference, status (enum), bookingDate, and links to which User and which Event