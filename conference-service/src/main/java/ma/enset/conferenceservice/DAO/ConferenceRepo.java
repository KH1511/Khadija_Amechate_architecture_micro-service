package ma.enset.conferenceservice.DAO;

import ma.enset.conferenceservice.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepo extends JpaRepository<Conference, Long> {
}
