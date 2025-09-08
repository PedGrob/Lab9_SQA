package kku.sqa.lab.service;

import java.util.List;
import java.util.stream.Collectors;
import kku.sqa.lab.api.MovieService;
import kku.sqa.lab.model.Movie;

// Class Declaration
public class FavoriteMovie {

 // Dependency
	private MovieService movieService;
	
 // Constructor & Dependency Injection
	public FavoriteMovie(MovieService movieService) {
		super();
		this.movieService = movieService;
	}
	
 // Core Logic
	public List<Movie> getMovie(String username, String playlist) {
		
		// Delegation: มอบหมายให้ movieService ไปหาหนังทั้งหมดมาก่อน
		List<Movie> allMovies = movieService.getMoviesByUsername(username);
		
		// Filtering Logic: ใช้ Stream API เพื่อกรองผลลัพธ์
		return allMovies.stream()
                     .filter(movie -> movie.getPlaylists().equalsIgnoreCase(playlist))
                     .collect(Collectors.toList());
	}
}