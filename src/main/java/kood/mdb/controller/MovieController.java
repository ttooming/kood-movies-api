
package kood.mdb.controller;

import kood.mdb.entity.Movie;
import kood.mdb.dto.MovieResponse;
import kood.mdb.entity.Actor;
import kood.mdb.service.MovieService;
import kood.mdb.exception.BadRequestException;
import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import jakarta.validation.Valid;
import java.util.Set;

// import java.util.List;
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
    public Page<MovieResponse> fetchMovies(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Long genre,
            @RequestParam(required = false) Long actor,
            @RequestParam(required = false) String title,
            Pageable pageable) {

        if (pageable.getPageNumber() < 0) {
            throw new BadRequestException("Page index must be >= 0");
        }

        if (pageable.getPageSize() > 50) {
            throw new BadRequestException("Page size must be <= 50");
        }
        
        if (title != null) {
            return movieService.getMoviesByTitle(title, pageable);
        }
        if (year != null) {
            return movieService.getMoviesByReleaseYear(year, pageable);
        }
        if (genre != null) {
            return movieService.getMoviesByGenre(genre, pageable);
        }
        if (actor != null) {
            return movieService.getMoviesByActor(actor, pageable);
        }

        return movieService.getAllMovies(pageable);
    }

    @GetMapping("/search")
public Page<MovieResponse> searchMovies(
        @RequestParam String title,
        Pageable pageable) {

    if (pageable.getPageSize() > 50) {
        throw new BadRequestException("Page size must be <= 50");
    }

    return movieService.getMoviesByTitle(title, pageable);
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