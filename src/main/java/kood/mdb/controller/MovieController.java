package kood.mdb.controller;

import kood.mdb.entity.Movie;
import kood.mdb.service.MovieService;

import org.springframework.http.HttpStatus;
//Spring Boot imports
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Set;

import jakarta.validation.Valid;

@RestController // Handles queries
@RequestMapping("/api/movies") // endpoint
public class MovieController {

    private final MovieService movieService; // Maker of connections

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Creating and
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Creates right status code for creating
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
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // Get movies by year
    @GetMapping("/movies")
    public List<Movie> getMoviesByYear(@RequestParam(name = "year", required = false) Integer year) {
        if (year != null) {
            return movieService.getMoviesByReleaseYear(year);
        }
        return movieService.fetchMovieList();
    }

    // Updating (PATCH)
    @PatchMapping("/{id}")
    public Movie updateMovie(@RequestBody Movie movie, @PathVariable Long id,
            @RequestParam(required = false) Set<Long> genreIds, @RequestParam(required = false) Set<Long> actorIds) {
        return movieService.updateMovie(id, movie, genreIds, actorIds);
    }

    // Updating genres (PATCH, URL)
    @PatchMapping("/movies/{movieId}/genres/{genreId}")
    public ResponseEntity<Movie> addGenreToMovie(
            @PathVariable Long movieId,
            @PathVariable Long genreId) {
        Movie updated = movieService.addGenreToMovie(movieId, genreId);
        return ResponseEntity.ok(updated);
    }

    // Updating actors (PATCH, URL)
    @PatchMapping("/movies/{movieId}/actors/{actorId}")
    public ResponseEntity<Movie> addActorToMovie(
            @PathVariable Long movieId,
            @PathVariable Long actorId) {
        Movie updated = movieService.addActorToMovie(movieId, actorId);
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/{id}/actors")
public Set<kood.mdb.entity.Actor> getActorsForMovie(@PathVariable Long id) {
    return movieService.getActorsForMovie(id);
}


    // Deletion
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Right response code
    public void deleteMovieById(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }
}
