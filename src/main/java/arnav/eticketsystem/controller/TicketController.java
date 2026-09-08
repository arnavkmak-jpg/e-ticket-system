package arnav.eticketsystem.controller;

import arnav.eticketsystem.dto.TicketRequest;
import arnav.eticketsystem.dto.TicketResponse;
import arnav.eticketsystem.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponse> bookTicket(@Valid @RequestBody TicketRequest request){
        return ResponseEntity.status(201).body(ticketService.addTicket(request));
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getAllTickets(){
        return ResponseEntity.ok(ticketService.getTickets());
    }

    @GetMapping ("/user/{userID}")
    public ResponseEntity<List<TicketResponse>> getTicketByUser(@PathVariable ("userID") Long userID){
        return ResponseEntity.ok(ticketService.getTicketByUser(userID));
    }

    @GetMapping ({"/events/{eventID}"})
    public ResponseEntity<List<TicketResponse>> getTicketByEvent(@PathVariable ("eventID") Long eventID){
        return ResponseEntity.ok(ticketService.getTicketByEvent(eventID));
    }

    @DeleteMapping ("{ticketID}")
    public ResponseEntity<Void> deleteTicket (@PathVariable ("ticketID") Long id){
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

}
