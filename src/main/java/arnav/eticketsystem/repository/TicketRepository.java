package arnav.eticketsystem.repository;

import arnav.eticketsystem.model.Events;
import arnav.eticketsystem.model.Tickets;
import arnav.eticketsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Tickets,Long> {
    List<Tickets> findByUser(User user);
    List<Tickets> findByEvent(Events events);
    Optional<Tickets> findByUserAndEvent(User user, Events events);
}
