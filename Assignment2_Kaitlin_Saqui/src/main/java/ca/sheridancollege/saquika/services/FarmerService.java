package ca.sheridancollege.saquika.services;

import java.util.List;

import ca.sheridancollege.saquika.domain.Farmer;

public interface FarmerService {
	public List<Farmer> findAll();
	public Farmer findById(Long id);
	public Farmer findByName(String name);
	public Farmer save(Farmer farmer);
}
