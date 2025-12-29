package ma.enset.keynoteservice.Service;

import ma.enset.keynoteservice.DAO.KeynoteRepo;
import ma.enset.keynoteservice.DTO.KeynoteDTO;
import ma.enset.keynoteservice.Mapper.KeynoteMapper;
import ma.enset.keynoteservice.entities.Keynote;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KeynoteService {

    private final KeynoteRepo repository;
    private final KeynoteMapper mapper;

    public KeynoteService(KeynoteRepo repository, KeynoteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<KeynoteDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public KeynoteDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }

    public KeynoteDTO create(KeynoteDTO dto) {
        Keynote entity = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(entity));
    }

    public KeynoteDTO update(Long id, KeynoteDTO dto) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNom(dto.getNom());
                    existing.setPrenom(dto.getPrenom());
                    existing.setEmail(dto.getEmail());
                    existing.setFonction(dto.getFonction());
                    return mapper.toDTO(repository.save(existing));
                })
                .orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
