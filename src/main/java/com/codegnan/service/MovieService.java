package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Movie;
public interface MovieService {
	
	public Movie addMovie(Movie movie);

	public List<Movie>getAllMovies();

	public Movie getMovieById(Long id);

	public void deleteMovie(Long id);

}
