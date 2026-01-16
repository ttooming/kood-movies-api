package kood.mdb.controller;

import kood.mdb.entity.Actor;
import kood.mdb.entity.Movie;
import kood.mdb.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // --------------------
    // HEALTH CHECK
    // --------------------
    @GetMapping("/health")
    public String health() {
        return "Movie API is working";
    }

    // --------------------
    // CREATE
    // --------------------
    @PostMapping
    public Movie createMovie(
            @RequestBody Movie movie,
            @RequestParam(required = false) Set<Long> genreIds,
            @RequestParam(required = false) Set<Long> actorIds
    ) {
        return movieService.createMovie(movie, genreIds, actorIds);
    }

    // --------------------
    // READ ALL
    // --------------------
    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.fetchGenreList();
    }

    // --------------------
    // READ BY ID
    // --------------------
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // --------------------
    // FILTER BY YEAR
    // --------------------
    @GetMapping("/year/{year}")
    public List<Movie> getMoviesByYear(@PathVariable Integer year) {
        return movieService.getMoviesByReleaseYear(year);
    }

    // --------------------
    // FILTER BY GENRE
    // --------------------
    @GetMapping("/genre/{genreId}")
    public List<Movie> getMoviesByGenre(@PathVariable Long genreId) {
        return movieService.getMoviesByGenre(genreId);
    }

    // --------------------
    // FILTER BY ACTOR
    // --------------------
    @GetMapping("/actor/{actorId}")
    public List<Movie> getMoviesByActor(@PathVariable Long actorId) {
        return movieService.getMoviesByActor(actorId);
    }

    // --------------------
    // GET ACTORS FOR MOVIE
    // --------------------
    @GetMapping("/{movieId}/actors")
    public Set<Actor> getActorsForMovie(@PathVariable Long movieId) {
        return movieService.getActorsForMovie(movieId);
    }

    // --------------------
    // UPDATE (PATCH)
    // --------------------
    @PatchMapping("/{id}")
    public Movie updateMovie(
            @PathVariable Long id,
            @RequestBody Movie movie
    ) {
        return movieService.updateMovie(movie, id);
    }

    // --------------------
    // DELETE
    // --------------------
    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }
}
