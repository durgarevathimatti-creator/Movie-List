package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Movie;
import com.codegnan.repository.MovieRepository;
@Service
public class MovieServiceImpl implements MovieService{
	private MovieRepository repo;
	
	public MovieServiceImpl(MovieRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public Movie addMovie(Movie movie) {
		
		return repo.save(movie);
	}

	@Override
	public List<Movie> getAllMovies() {
		
		return repo.findAll();
	}

	@Override
	public Movie getMovieById(Long id) {
		
		return repo.findById(id).orElse(null);
	}

	@Override
	public void deleteMovie(Long id) {
		repo.deleteById(id);
		
	}

	

}
