package ca.sheridancollege.saquika.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.sheridancollege.saquika.services.VideoGameService;
import ca.sheridancollege.saquika.domain.VideoGame;
import ca.sheridancollege.saquika.repositories.VideoGameRepository;
import lombok.AllArgsConstructor;

@Service			
@AllArgsConstructor
public class VideoGameServiceImpl implements VideoGameService{
	private VideoGameRepository videogameRepository;

	@Override
	public List<VideoGame> findAll() {
	
		return videogameRepository.findAll();
	}

	@Override
	public VideoGame findById(Long id) {
		if(videogameRepository.findById(id).isPresent())
			return videogameRepository.findById(id).get();
		else
			return null;
	}

	@Override
	public VideoGame findByName(String name) {
		if(videogameRepository.findByName(name).isPresent())
			return videogameRepository.findByName(name).get();
		else
		    return null;
	}

	@Override
	public VideoGame save(VideoGame videogame) {
		return videogameRepository.save(videogame);
	}

	@Override
	public void deleteById(Long id) {
		videogameRepository.deleteById(id);
	}
}
