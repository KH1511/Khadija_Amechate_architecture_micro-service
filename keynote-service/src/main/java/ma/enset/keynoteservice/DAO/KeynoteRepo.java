package ma.enset.keynoteservice.DAO;

import ma.enset.keynoteservice.entities.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KeynoteRepo extends JpaRepository<Keynote, Long> {}
