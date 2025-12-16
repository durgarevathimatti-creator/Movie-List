package com.codegnan.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.codegnan.model.Movie;
import com.codegnan.service.MovieService;


@Controller
@RequestMapping("/movies")
public class MovieController {
	private final MovieService service;

	public MovieController(MovieService service) {
		super();
		this.service = service;
	}
	
	//list employees
	@RequestMapping(method=RequestMethod.GET)
	public ModelAndView listMovies() {
		List<Movie>movies=service.getAllMovies();
		return new ModelAndView("movie-list","movies",movies);
	}
	
	@RequestMapping(value="/new",method=RequestMethod.GET)
	public ModelAndView showForm() {
		return new ModelAndView("movie-form","movie",new Movie());
	}
	
	@RequestMapping(method=RequestMethod.POST)
	public String saveMovie(@ModelAttribute("movie")Movie movie) {
		service.addMovie(movie);
		return "redirect:/movies";
	}
	
	//edit form
	@RequestMapping(value="/edit/{id}",method=RequestMethod.GET)
	public ModelAndView editMovie(@PathVariable Long id) {
		Movie movie =service.getMovieById(id);
		return new ModelAndView("movie-form","movie",movie);
	}
	
	//delete employee
	@RequestMapping(value="/delete/{id}",method=RequestMethod.GET)
	public String deleteMovie(@PathVariable Long id) {
		service.deleteMovie(id);
		return "redirect:/movies";
	}
}
