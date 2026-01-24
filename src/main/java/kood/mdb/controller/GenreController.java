package kood.mdb.controller;

import kood.mdb.dto.MovieListItemDto;
import kood.mdb.entity.Genre;
import kood.mdb.service.GenreService;
import kood.mdb.service.MovieService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;
    private final MovieService movieService;

    public GenreController(GenreService genreService, MovieService movieService) {
        this.genreService = genreService;
        this.movieService = movieService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Genre createGenre(@RequestBody @Valid Genre genre) {
        return genreService.createGenre(genre);
    }

    // READ ALL
    @GetMapping
    public List<Genre> getAllGenres() {
        return genreService.fetchGenreList();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Genre getGenreById(@PathVariable Long id) {
        return genreService.getGenreById(id);
    }

    // GET MOVIES BY GENRE
    @GetMapping("/{id}/movies")
    public List<MovieListItemDto> getMoviesForGenre(@PathVariable Long id) {
        return genreService.getMoviesForGenre(id)
                .stream()
                .map(movieService::toListItem)
                .toList();
    }

    // UPDATE (PATCH)
    @PatchMapping("/{id}")
    public Genre updateGenre(
            @PathVariable Long id,
            @RequestBody Genre genre) {
        return genreService.updateGenre(id, genre);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean force) {

        genreService.deleteGenre(id, force);

    }
}
