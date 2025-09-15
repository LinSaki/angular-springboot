package ca.sheridancollege.saquika.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.sheridancollege.saquika.services.FarmerService;
import ca.sheridancollege.saquika.domain.Farmer;
import ca.sheridancollege.saquika.repositories.FarmerRepository;
import lombok.AllArgsConstructor;

@Service			
@AllArgsConstructor
public class FarmerServiceImpl implements FarmerService{
	private FarmerRepository farmerRepository;

	@Override
	public List<Farmer> findAll() {
	
		return farmerRepository.findAll();
	}

	@Override
	public Farmer findById(Long id) {
		if(farmerRepository.findById(id).isPresent())
			return farmerRepository.findById(id).get();
		else
			return null;
	}

	@Override
	public Farmer findByName(String name) {
		if(farmerRepository.findByName(name).isPresent())
			return farmerRepository.findByName(name).get();
		else
		    return null;
	}

	@Override
	public Farmer save(Farmer farmer) {
		return farmerRepository.save(farmer);
	}
}
