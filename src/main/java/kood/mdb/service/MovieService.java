package kood.mdb.service;

import kood.mdb.entity.Movie;
import kood.mdb.entity.Genre;
import kood.mdb.dto.MovieResponse;
import kood.mdb.dto.GenreDto;
import kood.mdb.dto.MovieListItemDto;
import kood.mdb.dto.ActorDto;
import kood.mdb.entity.Actor;
import kood.mdb.exception.BadRequestException;
import kood.mdb.exception.ResourceNotFoundException;
import kood.mdb.repository.MovieRepository;
import kood.mdb.repository.GenreRepository;
import kood.mdb.repository.ActorRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import jakarta.transaction.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final ActorRepository actorRepository;
    private final GenreService genreService;

    public MovieService(
            MovieRepository movieRepository,
            GenreRepository genreRepository,
            ActorRepository actorRepository,
            GenreService genreService) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.actorRepository = actorRepository;
        this.genreService = genreService;
    }

    // Hibernate loading
    public MovieResponse toResponse(Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getReleaseYear(),
                movie.getDuration(),
                movie.getGenres().stream().map(g -> new GenreDto(g.getId(), g.getName()))
                        .collect(Collectors.toSet()),
                movie.getActors().stream()
                        .map(a -> new ActorDto(a.getId(), a.getName()))
                        .collect(Collectors.toSet()));
    }

    // Used for list endpoints to avoid circular JSON serialization
    public MovieListItemDto toListItem(Movie movie) {
        return new MovieListItemDto(
                movie.getId(),
                movie.getTitle(),
                movie.getReleaseYear(),
                movie.getDuration());
    }

    // CREATE
    public Movie createMovie(Movie movie, Set<Long> genreIds, Set<Long> actorIds) {
        if (genreIds != null && !genreIds.isEmpty()) {
            movie.getGenres().addAll(genreRepository.findAllById(genreIds));
        }
        if (actorIds != null && !actorIds.isEmpty()) {
            movie.getActors().addAll(actorRepository.findAllById(actorIds));
        }
        return movieRepository.save(movie);
    }

    // READ ALL
    public Page<MovieResponse> getMoviesByTitle(String title, Pageable pageable) {
        return movieRepository
                .findByTitleContainingIgnoreCase(title, pageable)
                .map(this::toResponse);
    }

    public Page<MovieResponse> getAllMovies(Pageable pageable) {
        return movieRepository
                .findAll(pageable)
                .map(this::toResponse);
    }

    // FILTERS

    public Page<MovieResponse> getMoviesByReleaseYear(Integer releaseYear, Pageable pageable) {
        return movieRepository
                .findByReleaseYear(releaseYear, pageable)
                .map(this::toResponse);
    }

    public Page<MovieResponse> getMoviesByGenre(Long genreId, Pageable pageable) {
        return movieRepository
                .findByGenres_Id(genreId, pageable)
                .map(this::toResponse);
    }

    public Page<MovieResponse> getMoviesByActor(Long actorId, Pageable pageable) {
        return movieRepository
                .findByActors_Id(actorId, pageable)
                .map(this::toResponse);
    }

    // GET BY ID
    public Movie getMovieById(Long id) {
        if (id == null) {
            throw new BadRequestException("Movie ID must be submitted");
        }
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
    }

    // GET ACTORS FOR MOVIE
    @Transactional
    public Set<Actor> getActorsForMovie(Long movieId) {
        Movie movie = getMovieById(movieId);
        return movie.getActors();
    }

    // UPDATE MOVIE
    @Transactional
    public Movie updateMovie(Long id, Movie updateMovie, Set<Long> genreIds, Set<Long> actorIds) {
        Movie existingMovie = getMovieById(id);

        if (updateMovie.getTitle() != null && !updateMovie.getTitle().isBlank()) {
            existingMovie.setTitle(updateMovie.getTitle());
        }

        if (updateMovie.getReleaseYear() != null) {
            existingMovie.setReleaseYear(updateMovie.getReleaseYear());
        }

        if (updateMovie.getDuration() != null) {
            existingMovie.setDuration(updateMovie.getDuration());
        }

        if (genreIds != null) {
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(genreIds));
            existingMovie.getGenres().forEach(a -> a.getMovies().remove(existingMovie));
            existingMovie.getGenres().clear();
            existingMovie.setGenres(genres);
            genres.forEach(a -> a.getMovies().add(existingMovie));
        }

        if (actorIds != null) {
            Set<Actor> actors = new HashSet<>(actorRepository.findAllById(actorIds));
            existingMovie.getActors().forEach(a -> a.getMovies().remove(existingMovie));
            existingMovie.getActors().clear();
            existingMovie.setActors(actors);
            actors.forEach(a -> a.getMovies().add(existingMovie));
            System.out.println(existingMovie.getActors().stream()
                    .map(Actor::getName)
                    .toList());
        }

        return movieRepository.save(existingMovie);
    }

    // ADD GENRE TO MOVIE
    @Transactional
    public Movie addGenreToMovie(Long movieId, Long genreId) {
        Movie movie = getMovieById(movieId);
        Genre genre = genreService.getGenreById(genreId);

        movie.getGenres().add(genre);
        genre.getMovies().add(movie);

        return movieRepository.save(movie);
    }

    // ✅ ADD ACTOR TO MOVIE (PATCH)
    @Transactional
    public Movie updateMovieActors(Long movieId, List<Long> actorIds) {

        Movie movie = getMovieById(movieId);

        List<Actor> actors = actorRepository.findAllById(actorIds);

        if (actors.size() != actorIds.size()) {
            throw new ResourceNotFoundException("One or more actors not found");
        }
        movie.getActors().forEach(a -> a.getMovies().remove(movie));
        movie.getActors().clear();

        for (Actor actor : actors) {
            movie.getActors().add(actor);
            actor.getMovies().add(movie);
        }
        return movieRepository.save(movie);
    }

    // DELETE
    public void deleteMovie(Long id) {
        Movie movie = getMovieById(id);
        movieRepository.delete(movie);
    }

}
