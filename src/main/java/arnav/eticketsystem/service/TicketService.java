package arnav.eticketsystem.service;

import arnav.eticketsystem.dto.TicketRequest;
import arnav.eticketsystem.dto.TicketResponse;
import arnav.eticketsystem.exception.BadRequestException;
import arnav.eticketsystem.exception.NotFoundException;
import arnav.eticketsystem.model.Events;
import arnav.eticketsystem.model.TicketStatus;
import arnav.eticketsystem.model.Tickets;
import arnav.eticketsystem.model.User;
import arnav.eticketsystem.repository.EventRepository;
import arnav.eticketsystem.repository.TicketRepository;
import arnav.eticketsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    private TicketResponse toResponse(Tickets tickets){ // helper method to return response with all fields of entity
        return new TicketResponse(
                tickets.getId(),
                tickets.getBookingRef(),
                tickets.getStatus(),
                tickets.getBookingDate(),
                tickets.getUser().getEmail(),
                tickets.getEvents().getName(),
                tickets.getEvents().getDate()
        );
    }

    // 1- CREATE
    @Transactional
    public TicketResponse addTicket(TicketRequest request){
         User user = userRepository.findById(request.userID()) // check if the user and the events exist
                 .orElseThrow(()->new RuntimeException("User not found"));
        Events events = eventRepository.findById(request.eventID())
                .orElseThrow(()->new RuntimeException("Event not found"));
        ticketRepository.findByUserAndEvents(user,events)  // checks if both the user and events already exists for a ticket if they do we learn the ticket is already booked
                .ifPresent(tickets -> {throw new BadRequestException("ticket already booked");});

        if (events.getAvailableSeats()<=0){
            throw new BadRequestException("No seats available");
        }

        Tickets tickets = Tickets.builder() // creating a new ticket
                .bookingRef("TKT-"+System.currentTimeMillis()) // we set the booking reference to a custom code each starting with TKT prefix and suffix that is current time in milliseconds so it's unique each time
                .status(TicketStatus.BOOKED)  // set the ticket to booked upon creation
                .bookingDate(LocalDateTime.now()) // the date+time of booked shows the exact date+time
                .user(user) // displays the user that booked the ticket
                .events(events) // displays the events for which the ticket was booked
                .build();

        events.setAvailableSeats(events.getAvailableSeats()-1);
        eventRepository.save(events);

        return toResponse(ticketRepository.save(tickets));


    }

    // 2- READ
    public List<TicketResponse> getTickets(){
        return ticketRepository.findAll()  // find all the tickets and return them
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

    }

    public List<TicketResponse> getTicketByUser(Long userID){
        User user = userRepository.findById(userID) // check if the user exists
                        .orElseThrow(()->new NotFoundException("User not found"));
        return ticketRepository.findByUser(user) // return the list of tickets the user has
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<TicketResponse> getTicketByEvent(Long eventID){
        Events events = eventRepository.findById(eventID) // check if the event exists
                .orElseThrow(()->new NotFoundException("Event not found"));

        return ticketRepository.findByEvents(events) // return the list of tickets for a following event
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // 3 - DELETE

    public void deleteTicket(Long id){
        Tickets tickets = ticketRepository.findById(id) // check if the ticket exists
                        .orElseThrow(()->new NotFoundException("Ticket not found"));
        ticketRepository.delete(tickets); // delete the ticket

    }
}
