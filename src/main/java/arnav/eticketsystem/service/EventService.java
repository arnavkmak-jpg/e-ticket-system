package arnav.eticketsystem.service;

import arnav.eticketsystem.dto.EventRequest;
import arnav.eticketsystem.dto.EventResponse;
import arnav.eticketsystem.exception.BadRequestException;
import arnav.eticketsystem.exception.NotFoundException;
import arnav.eticketsystem.model.Events;
import arnav.eticketsystem.model.EventsCategory;
import arnav.eticketsystem.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    private EventResponse toResponse(Events event){ //  helper method for returning response containing all entity fields
        return new EventResponse(
                event.getId(),
                event.getName(),
                event.getCategory(),
                event.getVenue(),
                event.getDate(),
                event.getTime(),
                event.getTotalSeats(),
                event.getAvailableSeats(),
                event.getPrice()
        );

    }
    // 1- CREATE
    public EventResponse addEvent(EventRequest request){
        eventRepository.findByName(request.name()) // check if the event name is present if it is present throw exception
                .ifPresent(event -> {throw new BadRequestException("Event already exists");});

        Events events = Events.builder() // using lombok to create a custom local constructor
                .name(request.name())
                .category(request.category())
                .venue(request.venue())
                .date(request.date())
                .time(request.time())
                .totalSeats(request.totalSeats())
                .availableSeats(request.totalSeats())
                .price(request.price())
                .build();

        return toResponse(eventRepository.save(events));
    }

    // 2- READ
    public List<EventResponse> getEvent(){  // get all events
       return eventRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public EventResponse getByName(String name){ // get by event name
        return eventRepository.findByName(name)
                .map(this::toResponse)
                .orElseThrow(()->new NotFoundException("Event not found"));
    }

    public List<EventResponse> getByCategory(EventsCategory category){  // get a list of all events by category
        return eventRepository.findByCategory(category)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

    }

    public List<EventResponse> getByVenue(String venue){  // get a list of all events by Venue
        return eventRepository.findByVenue(venue)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EventResponse> getByDate(LocalDate date){  // get a list of all events by date
        return eventRepository.findByDate(date)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EventResponse> getBetweenPrice(Double min, Double max){ // get a list of all events between the minimum and maximum price range
        return eventRepository.findByPriceBetween(min,max)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // 3- UPDATE

    @Transactional
    public EventResponse updateEvent(Long id, EventRequest request){
        Events events = eventRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Event not found"));

        if (request.name()!=null && !Objects.equals(events.getName(),request.name())){ // checks for all fields if they are valid
            events.setName(request.name());
        }
        if (request.category()!=null && !Objects.equals(events.getCategory(),request.category())){
            events.setCategory(request.category());
        }
        if (request.venue()!=null && !Objects.equals(events.getVenue(),request.venue())){
            events.setVenue(request.venue());
        }
        if (request.date()!=null && !Objects.equals(events.getDate(),request.date())){
            events.setDate(request.date());
        }
        if (request.time()!=null && !Objects.equals(events.getTime(),request.time())){
            events.setTime(request.time());
        }
        if (request.totalSeats()!=null && !Objects.equals(events.getTotalSeats(),request.totalSeats())){
            events.setTotalSeats(request.totalSeats());
        }
        if (request.price()!=null && !Objects.equals(events.getPrice(),request.price())){
            events.setPrice(request.price());
        }

        return toResponse(eventRepository.save(events)); // updates the field and returns it


    }

    // 4- DELETE

    public void deleteEvent(Long id){ // method for deleting an event
        Events events = eventRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Event not found"));
        eventRepository.delete(events);

    }





}
