
package kood.mdb.controller;

import kood.mdb.entity.Movie;
import kood.mdb.dto.MovieResponse;
import kood.mdb.entity.Actor;
import kood.mdb.service.MovieService;
import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // CREATE
    // POST /api/movies?genreIds=1,2&actorIds=3,4
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie createMovie(
            @Valid @RequestBody Movie movie,
            @RequestParam(required = false) Set<Long> genreIds,
            @RequestParam(required = false) Set<Long> actorIds) {
        return movieService.createMovie(movie, genreIds, actorIds);
    }

    // READ + FILTER
    // GET /api/movies?year=2006
    // GET /api/movies?genre=1
    // GET /api/movies?actor=2
    @GetMapping
    public List<MovieResponse> fetchMovies(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Long genre,
            @RequestParam(required = false) Long actor) {

        if (year != null) {
            return movieService.getMoviesByReleaseYear(year)
                    .stream()
                    .map(movieService::toResponse)
                    .toList();
        }
        if (genre != null) {
            return movieService.getMoviesByGenre(genre)
                    .stream()
                    .map(movieService::toResponse)
                    .toList();
        }
        if (actor != null) {
            return movieService.getMoviesByActor(actor)
                    .stream()
                    .map(movieService::toResponse)
                    .toList();
        }

        return movieService.fetchMovieList()
                .stream()
                .map(movieService::toResponse)
                .toList();
    }

    // GET BY ID
    // GET /api/movies/24
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // GET ACTORS FOR MOVIE
    // GET /api/movies/24/actors
    @GetMapping("/{movieId}/actors")
    public Set<Actor> getActorsForMovie(@PathVariable Long movieId) {
        return movieService.getActorsForMovie(movieId);
    }

    // PATCH MOVIE (fields, genres, actors via IDs)
    // PATCH /api/movies/24
    @PatchMapping("/{id}")
    public Movie updateMovie(
            @PathVariable Long id,
            @RequestBody Movie movie,
            @RequestParam(required = false) Set<Long> genreIds,
            @RequestParam(required = false) Set<Long> actorIds) {
        return movieService.updateMovie(id, movie, genreIds, actorIds);
    }

    // ✅ PATCH ADD ACTOR TO MOVIE (SEE OLI SINU BLOKKER)
    // PATCH /api/movies/24/actors/4
    @PatchMapping("/{movieId}/actors/{actorId}")
    public Movie addActorToMovie(
            @PathVariable Long movieId,
            @PathVariable Long actorId) {
        return movieService.addActorToMovie(movieId, actorId);
    }

    // DELETE
    // DELETE /api/movies/24
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }
}