package kood.mdb.controller;

import kood.mdb.entity.Movie;
import kood.mdb.service.MovieService;

import org.springframework.web.bind.annotation.DeleteMapping;
//Spring Boot imports
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Set;

import jakarta.validation.Valid;

@RestController // Handles queries
@RequestMapping("/api/movies") // LocalHost address
public class MovieController {

    private final MovieService movieService; // Maker of connections

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Creating and saving
    @PostMapping
    public Movie createMovie(@Valid @RequestBody Movie movie, @RequestParam(required = false) Set<Long> genreIds,
            @RequestParam(required = false) Set<Long> actorIds) {
        return movieService.createMovie(movie, genreIds, actorIds);
    }

    // Reading
    @GetMapping
    public List<Movie> fetchMovieList() {
        return movieService.fetchMovieList();
    }

    // Get movie by ID
    @GetMapping("{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // Updating (PATCH)
    @PatchMapping("/{id}")
    public Movie updateMovie(@RequestBody Movie movie, @PathVariable Long id) {
        return movieService.updateMovie(id, movie);
    }

    // Deletion
    @DeleteMapping("/{id}")
    public void deleteMovieById(Long id) {
        movieService.deleteMovie(id);
    }
}
