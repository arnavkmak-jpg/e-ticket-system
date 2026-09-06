package arnav.eticketsystem.repository;

import arnav.eticketsystem.model.Events;
import arnav.eticketsystem.model.EventsCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Events,Long> {
    Optional<Events> findByName(String name);
    Optional<Events> findByCategory(EventsCategory category);
    Optional<Events> findByVenue(String venue);
    Optional<Events> findByDate(LocalDate date);
    Optional<Events> findBetweenPrice(Double minPrice, Double maxPrice);


}
