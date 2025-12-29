package ma.enset.conferenceservice.Mapper;

import ma.enset.conferenceservice.DTO.ConferenceDTO;
import ma.enset.conferenceservice.DTO.ReviewDTO;
import ma.enset.conferenceservice.entities.Conference;
import ma.enset.conferenceservice.entities.Review;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConferenceMapper {
    ConferenceDTO toDto(Conference e);
    Conference toEntity(ConferenceDTO dto);

    ReviewDTO reviewToDto(Review r);
    Review reviewToEntity(ReviewDTO dto);
}
