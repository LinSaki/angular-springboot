package ca.sheridancollege.saquika.services;

import java.util.List;

import ca.sheridancollege.saquika.domain.VideoGame;

public interface VideoGameService {
	public List<VideoGame> findAll();
	public VideoGame findById(Long id);
	public VideoGame findByName(String name);
	public VideoGame save(VideoGame videogame);
	public void deleteById(Long id);
}
