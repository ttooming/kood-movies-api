package kood.mdb.controller;

import kood.mdb.entity.Genre;
import kood.mdb.service.GenreService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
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
