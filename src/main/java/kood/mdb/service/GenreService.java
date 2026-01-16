package kood.mdb.service;

import kood.mdb.entity.Genre;
import kood.mdb.exception.BadRequestException;
import kood.mdb.exception.ResourceNotFoundException;
import kood.mdb.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    // CREATE
    public Genre createGenre(Genre genre) {
        if (genre == null || genre.getName() == null || genre.getName().isBlank()) {
            throw new BadRequestException("Genre name must be provided");
        }
        return genreRepository.save(genre);
    }

    // READ ALL
    public List<Genre> fetchGenreList() {
        return genreRepository.findAll();
    }

    // READ BY ID
    public Genre getGenreById(Long id) {
        if (id == null) {
            throw new BadRequestException("Genre ID must be provided");
        }

        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre", id));
    }

    // UPDATE (PATCH)
    public Genre updateGenre(Genre updateGenre, Long id) {
        Genre existingGenre = getGenreById(id);

        if (updateGenre.getName() != null && !updateGenre.getName().isBlank()) {
            existingGenre.setName(updateGenre.getName());
        } else {
            throw new BadRequestException("Genre name must not be empty");
        }

        return genreRepository.save(existingGenre);
    }

    // DELETE
    public void deleteGenre(Long id) {
        Genre genre = getGenreById(id);
        genreRepository.delete(genre);
    }
}
