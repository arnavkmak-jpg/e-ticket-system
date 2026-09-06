package arnav.eticketsystem.dto;

import arnav.eticketsystem.model.EventsCategory;

import java.time.LocalDate;
import java.time.LocalTime;

public record EventRequest(
        String name,
        EventsCategory category,
        String venue,
        LocalDate date,
        LocalTime time,
        Integer totalSeats,
        Integer availableSeats,
        Double price
) {
}
