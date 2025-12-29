package ma.enset.conferenceservice.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    @Column(length = 2000)
    private String text;
    private Integer stars; // 1-5

    @ManyToOne
    @JoinColumn(name = "conference_id")
    private Conference conference;

}
