package ca.sheridancollege.saquika.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.saquika.domain.Farmer;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {
	Optional<Farmer>findByName(String name);
}
