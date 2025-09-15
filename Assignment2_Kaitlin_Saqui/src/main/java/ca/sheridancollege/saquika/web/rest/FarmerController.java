package ca.sheridancollege.saquika.web.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.saquika.domain.Farmer;
import ca.sheridancollege.saquika.repositories.FarmerRepository;
import ca.sheridancollege.saquika.services.FarmerService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/farmers")
public class FarmerController {
	private FarmerService fService;
	
	//get all farmers
	@GetMapping(value = {"", "/"})
	public List <Farmer> getAllFarmers(){
		return fService.findAll();
	}
		
	//get farmer details
	@GetMapping("/{id}")
	public Farmer getFarmerById(@PathVariable long id) {
		return fService.findById(id);	 
	}
	
	// Add new Farmer
	@PostMapping(value={""}, headers= {"Content-type=application/json"})
	public Farmer addFarmer(@RequestBody Farmer farmer) {
		farmer.setId(null);
		return fService.save(farmer);
		
	}
}
