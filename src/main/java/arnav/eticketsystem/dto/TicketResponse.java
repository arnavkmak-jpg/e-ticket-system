package arnav.eticketsystem.dto;

import arnav.eticketsystem.model.TicketStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TicketResponse(
        Long id,
        String bookingRef,
        TicketStatus status,
        LocalDateTime bookingDate,
        String userEmail,
        String eventName,
        LocalDate eventDate
) {
}
