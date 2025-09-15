package ca.sheridancollege.saquika.web.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.saquika.domain.Farmer;
import ca.sheridancollege.saquika.domain.VideoGame;
import ca.sheridancollege.saquika.repositories.FarmerRepository;
import ca.sheridancollege.saquika.repositories.VideoGameRepository;
import ca.sheridancollege.saquika.services.VideoGameService;
import lombok.AllArgsConstructor;

@RestController 
@AllArgsConstructor
@RequestMapping("/api/videogames")
public class VideoGameController { 
	private VideoGameService vService;
	
	//Get for all VideoGame
	@GetMapping(value = {"", "/"})
	public List <VideoGame> getAllVideoGames(){
		return vService.findAll();
	}
		
	//get videogame details
	@GetMapping("/{id}")
	public VideoGame getVideoGameById(@PathVariable long id) {
		return vService.findById(id);	 
	}
	
	// Add new videogame
	@PostMapping(value={""}, headers= {"Content-type=application/json"})
	public VideoGame addVideoGame(@RequestBody VideoGame videogame) {
		videogame.setId(null);
		return vService.save(videogame);
		
	}
		
	//Delete videogame
	@DeleteMapping(value={"/{id}"}) //CRUD - DELETE 
	public void deletevideogame(@PathVariable long id) {
		vService.deleteById(id);
	}
}
