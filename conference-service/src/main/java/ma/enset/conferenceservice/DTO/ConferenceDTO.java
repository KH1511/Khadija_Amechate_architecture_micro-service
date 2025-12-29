package ma.enset.conferenceservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConferenceDTO {
    private Long id;
    private String title;
    private String type;
    private LocalDate date;
    private Integer durationMinutes;
    private Integer attendeesCount;
    private Double score;
    private List<ReviewDTO> reviews;
}
