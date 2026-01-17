package kood.mdb.service;

//Needed packages
import kood.mdb.entity.Movie; //Package, where we derive methods
import kood.mdb.exception.BadRequestException;
import kood.mdb.exception.ResourceNotFoundException;
//import kood.mdb.entity.Genre;
import kood.mdb.entity.Actor;
import kood.mdb.repository.MovieRepository;
import kood.mdb.repository.GenreRepository;
import kood.mdb.repository.ActorRepository;
import org.springframework.stereotype.Service;
//Classes
import java.util.List;
import java.util.Set;

@Service // annotation, which describes the type of code
public class MovieService {

    // Final as end
    private final MovieRepository movieRepository;
    // private final GenreRepository genreRepository;
    // private final ActorRepository actorRepository;

    public MovieService(MovieRepository movieRepository, GenreRepository genreRepository,
            ActorRepository actorRepository) {// constructor injection
        this.movieRepository = movieRepository;
        // this.genreRepository = genreRepository;
        // this.actorRepository = actorRepository;
    }

    // Creating method by saving
    public Movie createMovie(Movie movie, Set<Long> genreIds, Set<Long> actorIds) {
        // Set<Genre> genres = Set.copyOf(genreRepository.findAllById(genreIds));
        // Set<Actor> actors = Set.copyOf(actorRepository.findAllById(actorIds));
        // movie.getGenres().addAll(genres);
        // movie.getActors().addAll(actors);
        return movieRepository.save(movie);
    }

    // Reading all method
    public List<Movie> fetchMovieList() {
        return movieRepository.findAll();
    }

    // Filtering
    public List<Movie> getMoviesByReleaseYear(Integer releaseYear) {
        if (releaseYear == null) {
            throw new BadRequestException("Release year must be submitted");
        }
        return movieRepository.findByReleaseYear(releaseYear);
    }

    public List<Movie> getMoviesByGenre(Long genreId) {
        return movieRepository.findByGenres_Id(genreId);
    }

    public List<Movie> getMoviesByActor(Long actorId) {
        return movieRepository.findByActors_Id(actorId);
    }

    // Finding movie by ID
    public Movie getMovieById(Long id) {
        if (id == null) {
            throw new BadRequestException("Movie ID must be submitted");
        }
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
    }

    // All actors in specific movie
    public Set<Actor> getActorsForMovie(Long movieId) {
        Movie movie = getMovieById(movieId); // gets particular movie first
        return movie.getActors(); // returns actors with method from Actors.java
    }

    // Update method (PATCH)
    public Movie updateMovie(Long id, Movie updateMovie) {
        Movie existingMovie = getMovieById(id);// Finding the final base for update
        // For movie name
        if (updateMovie.getTitle() != null && !updateMovie.getTitle().isBlank()) {
            existingMovie.setTitle(updateMovie.getTitle());
        }
        // For movie year
        if (updateMovie.getReleaseYear() != null) {
            existingMovie.setReleaseYear(updateMovie.getReleaseYear());
        }
        // For duration
        if (updateMovie.getDuration() != null) {
            existingMovie.setDuration(updateMovie.getDuration());
        }
        return movieRepository.save(existingMovie);
    }

    // Delete operation
    public void deleteMovie(Long id) {
        Movie movie = getMovieById(id);// finding actor from repository by id and saving as Actor in Actor class
        movieRepository.delete(movie); // nothing is returned
    }

}
