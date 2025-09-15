package ca.sheridancollege.saquika.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.saquika.domain.VideoGame;
@Repository
public interface VideoGameRepository extends JpaRepository<VideoGame, Long> {
	Optional<VideoGame>findByName(String name);
}
