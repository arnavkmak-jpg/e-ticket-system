package arnav.eticketsystem.controller;

import arnav.eticketsystem.dto.EventRequest;
import arnav.eticketsystem.dto.EventResponse;
import arnav.eticketsystem.model.EventsCategory;
import arnav.eticketsystem.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping ("api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;


    @PostMapping
    public ResponseEntity<EventResponse> addEvent(@Valid @RequestBody EventRequest request){
        return ResponseEntity.status(201).body(eventService.addEvent(request));
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> getAllEvents(){
        return ResponseEntity.ok(eventService.getEvent());
    }

    @GetMapping ("/name")
    public ResponseEntity<EventResponse> getEventName(@RequestParam String name){
        return ResponseEntity.ok(eventService.getByName(name));
    }

    @GetMapping ("/category")
    public  ResponseEntity<List<EventResponse>> sortByCategory(@RequestParam EventsCategory category){
        return ResponseEntity.ok(eventService.getByCategory(category));
    }

    @GetMapping ("/venue")
    public ResponseEntity<List<EventResponse>> sortByVenue(@RequestParam String venue){
        return ResponseEntity.ok(eventService.getByVenue(venue));
    }

    @GetMapping ("/date")
    public ResponseEntity<List<EventResponse>> sortByDate(@RequestParam LocalDate date){
        return ResponseEntity.ok(eventService.getByDate(date));
    }

    @GetMapping ("/price")
    public ResponseEntity<List<EventResponse>> priceRange(
            @RequestParam Double min,
            @RequestParam Double max){
        return ResponseEntity.ok(eventService.getBetweenPrice(min, max));
    }

    @PutMapping ("{eventID}")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable ("eventID") Long id,
            @Valid @RequestBody EventRequest request
    ){
        return ResponseEntity.ok(eventService.updateEvent(id,request));
    }

    @DeleteMapping ("{eventID}")
    public ResponseEntity<Void> deleteEvent(@PathVariable ("eventID") Long id){
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }


}
