package kood.mdb.controller;

import kood.mdb.entity.Genre;
import kood.mdb.service.GenreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // CREATE
    @PostMapping
    public Genre createGenre(@RequestBody Genre genre) {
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
            @RequestBody Genre genre
    ) {
        return genreService.updateGenre(genre, id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
    }
}
