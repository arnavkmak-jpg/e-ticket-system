package arnav.eticketsystem.dto;

import arnav.eticketsystem.model.Events;
import arnav.eticketsystem.model.TicketStatus;
import arnav.eticketsystem.model.User;

import java.time.LocalDateTime;

public record TicketRequest(
        String bookingRef,
        TicketStatus status,
        LocalDateTime bookingDate,
        Long userID,
        Long eventID
) {
}
