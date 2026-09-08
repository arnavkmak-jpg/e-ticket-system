package arnav.eticketsystem.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table (name = "tickets",
uniqueConstraints = @UniqueConstraint(
        name = "ticket_booking_reference",
columnNames = "bookingRef"))
public class Tickets {
    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false)
    private String bookingRef;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status;
    @Column(nullable = false)
    private LocalDateTime bookingDate;

    @ManyToOne
    @JoinColumn (name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn (name = "events_id")
    private Events events;
}
