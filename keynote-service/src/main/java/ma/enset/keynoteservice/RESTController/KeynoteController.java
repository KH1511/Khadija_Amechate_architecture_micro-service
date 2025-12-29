package ma.enset.keynoteservice.RESTController;

import ma.enset.keynoteservice.DTO.KeynoteDTO;
import ma.enset.keynoteservice.Service.KeynoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keynotes")
@CrossOrigin("*") // pour autoriser l'accès depuis Angular
public class KeynoteController {

    private final KeynoteService keynoteService;

    public KeynoteController(KeynoteService keynoteService) {
        this.keynoteService = keynoteService;
    }

    //Récupérer la liste de tous les keynotes
    @GetMapping
    public List<KeynoteDTO> findAll() {
        return keynoteService.findAll();
    }

    //Créer un nouveau keynote
    @PostMapping
    public ResponseEntity<KeynoteDTO> create(@RequestBody KeynoteDTO dto) {
        KeynoteDTO created = keynoteService.create(dto);
        return ResponseEntity.ok(created);
    }

    //Récupérer un keynote par son ID
    @GetMapping("/{id}")
    public ResponseEntity<KeynoteDTO> getOne(@PathVariable Long id) {
        KeynoteDTO dto = keynoteService.findById(id);
        return (dto != null) ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    //Supprimer un keynote
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        keynoteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    //Mettre à jour un keynote existant
    @PutMapping("/{id}")
    public ResponseEntity<KeynoteDTO> update(@PathVariable Long id, @RequestBody KeynoteDTO dto) {
        KeynoteDTO updated = keynoteService.update(id, dto);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}
