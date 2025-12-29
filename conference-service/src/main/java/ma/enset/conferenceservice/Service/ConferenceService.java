package ma.enset.conferenceservice.Service;

import ma.enset.conferenceservice.DTO.KeynoteDTO;
import ma.enset.conferenceservice.client.KeynoteClient;
import org.springframework.stereotype.Service;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ConferenceService {

    private final KeynoteClient keynoteClient;

    public ConferenceService(KeynoteClient keynoteClient) {
        this.keynoteClient = keynoteClient;
    }

    @CircuitBreaker(name = "keynoteService", fallbackMethod = "fallbackKeynote")
    public KeynoteDTO getKeynoteDetails(Long keynoteId) {
        return keynoteClient.getKeynote(keynoteId);
    }

    public KeynoteDTO fallbackKeynote(Long keynoteId, Throwable t) {
        KeynoteDTO fallback = new KeynoteDTO();
        fallback.setId(keynoteId);
        fallback.setNom("Indisponible");
        fallback.setPrenom("Service en maintenance");
        return fallback;
    }
}
