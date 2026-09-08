package arnav.eticketsystem.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table (name = "events",
        uniqueConstraints = @UniqueConstraint( name = "event_name", columnNames = "name"
))
public class Events {
    @Id
    @GeneratedValue
    private Long id;
    @Column (nullable = false)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    private EventsCategory category;
    @Column (nullable = false)
    private String venue;
    @Column (nullable = false)
    private LocalDate date;
    @Column (nullable = false)
    private LocalTime time;
    @Column (nullable = false)
    private Integer totalSeats;
    @Column (nullable = false)
    private Integer availableSeats;
    @Column (nullable = false)
    private Double price;

    @OneToMany (mappedBy = "Tickets")
    private List<Tickets> tickets;
}
