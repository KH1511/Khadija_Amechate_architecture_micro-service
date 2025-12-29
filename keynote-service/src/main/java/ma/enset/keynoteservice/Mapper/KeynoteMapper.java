package ma.enset.keynoteservice.Mapper;

import ma.enset.keynoteservice.DTO.KeynoteDTO;
import ma.enset.keynoteservice.entities.Keynote;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface KeynoteMapper {
    KeynoteDTO toDTO(Keynote entity);
    Keynote toEntity(KeynoteDTO dto);
}
