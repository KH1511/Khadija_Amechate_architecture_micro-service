package ma.enset.conferenceservice.client;

import ma.enset.conferenceservice.DTO.KeynoteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "keynote-service")
public interface KeynoteClient {
    @GetMapping("/api/keynotes/{id}")
    KeynoteDTO getKeynote(@PathVariable("id") Long id);
}