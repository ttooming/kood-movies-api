package kood.mdb.service;

//Needed packages
import kood.mdb.entity.Genre; //Package, where we derive methods
import kood.mdb.repository.GenreRepository;
import org.springframework.stereotype.Service;
//Classes
import java.util.List;

@Service // annotation, which describes the type of code
public class GenreService {

    private GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {// constructor injection
        this.genreRepository = genreRepository;
    }

    // Creating method by saving
    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    // Reading method
    public List<Genre> fetchGenreList() {
        return genreRepository.findAll();
    }

    // Finding genre by ID
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Genre was not found with ID:" + id));
    }

    // Update method (PATCH)
    public Genre updateGenre(Genre updateGenre, Long id) {
        Genre existingGenre = getGenreById(id);// Finding the final base for update
        // For genre name
        if (updateGenre.getName() != null && !updateGenre.getName().isBlank()) {
            existingGenre.setName(updateGenre.getName());
        }
        return genreRepository.save(existingGenre);
    }

    // Delete operation
    public void deleteGenre(Long id) {
        Genre genre = getGenreById(id);// finding genre from repository by id and saving as Genre in Genre class
        genreRepository.delete(genre); // nothing is returned
    }
}
