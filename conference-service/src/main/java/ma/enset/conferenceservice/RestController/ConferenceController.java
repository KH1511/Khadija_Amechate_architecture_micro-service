package ma.enset.conferenceservice.RestController;

import ma.enset.conferenceservice.DTO.KeynoteDTO;
import ma.enset.conferenceservice.Service.ConferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conferences")
public class ConferenceController {

    private final ConferenceService service;

    public ConferenceController(ConferenceService service) {
        this.service = service;
    }

    @GetMapping("/{confId}/keynote/{keynoteId}")
    public ResponseEntity<KeynoteDTO> getKeynoteInfo(@PathVariable Long confId, @PathVariable Long keynoteId) {
        KeynoteDTO keynote = service.getKeynoteDetails(keynoteId);
        return ResponseEntity.ok(keynote);
    }
}
