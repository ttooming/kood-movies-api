package kood.mdb.service;

import kood.mdb.entity.Actor;
import kood.mdb.entity.Movie;
import kood.mdb.exception.BadRequestException;
import kood.mdb.exception.ResourceNotFoundException;
import kood.mdb.repository.MovieRepository;
import kood.mdb.repository.ActorRepository;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ActorService {

    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    public ActorService(ActorRepository actorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }

    // CREATE
    public Actor createActor(Actor actor) {
        if (actor == null || actor.getName() == null || actor.getName().isBlank()) {
            throw new BadRequestException("Actor name must be provided");
        }
        return actorRepository.save(actor);
    }

    // READ ALL AND SEARCH
    public List<Actor> fetchActorList(String name) {
        if (name != null && !name.isBlank()) {
            return actorRepository.findByNameContainingIgnoreCase(name);
        }
        return actorRepository.findAll();
    }

    // READ BY ID
    public Actor getActorById(Long id) {
        if (id == null) {
            throw new BadRequestException("Actor ID must be provided");
        }

        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor", id));
    }

    // All movies for specific actor
    public List<Movie> getMoviesForActor(Long actorId) {
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor", actorId));

        return List.copyOf(actor.getMovies());
    }

    // UPDATE (PATCH)
    public Actor updateActor(Long id, Actor updatedActor, Set<Long> movieIds) {
        Actor existingActor = getActorById(id);

        if (updatedActor.getName() != null && !updatedActor.getName().isBlank()) {
            existingActor.setName(updatedActor.getName());
        }

        if (updatedActor.getBirthDate() != null) {
            existingActor.setBirthDate(updatedActor.getBirthDate());
        }
        // For PATCH in Actor: "movieIds": [1, 2, 3]
        if (movieIds != null) {
            Set<Movie> movies = new HashSet<>(movieRepository.findAllById(movieIds));
            existingActor.getMovies().clear();
            existingActor.getMovies().addAll(movies);
        }

        return actorRepository.save(existingActor);
    }

    // DELETE
    @Transactional
    public void deleteActor(Long actorId, boolean force) {

        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor", actorId));

        // ❌ ilma force'ita ei luba
        if (!force && !actor.getMovies().isEmpty()) {
            throw new BadRequestException(
                    "Actor has associated movies. Use force=true to delete.");
        }

        // ✅ force delete: eemalda seosed
        if (force) {
            actor.getMovies().forEach(movie -> movie.getActors().remove(actor));
            actor.getMovies().clear();
        }

        // kustuta actor
        actorRepository.delete(actor);
    }

}
