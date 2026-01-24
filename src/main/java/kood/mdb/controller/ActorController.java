package kood.mdb.controller;

import kood.mdb.dto.MovieResponse;
import kood.mdb.entity.Actor;
import kood.mdb.service.ActorService;
import kood.mdb.service.MovieService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;
    private final MovieService movieService;

    public ActorController(ActorService actorService, MovieService movieService) {
        this.actorService = actorService;
        this.movieService = movieService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor createActor(@RequestBody @Valid Actor actor) {
        return actorService.createActor(actor);
    }

    // READ ALL AND SEARCH
    @GetMapping
    public List<Actor> getAllActors(
            @RequestParam(required = false) String name) {
        return actorService.fetchActorList(name);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable Long id) {
        return actorService.getActorById(id);
    }

    // GET MOVIES FOR ACTOR
    @GetMapping("/{id}/movies")
    public List<MovieResponse> getMoviesForActor(@PathVariable Long id) {
        return actorService.getMoviesForActor(id)
                .stream()
                .map(movieService::toResponse)
                .toList();
    }

    // UPDATE (PATCH)
    @PatchMapping("/{id}")
    public Actor updateActor(
            @PathVariable Long id,
            @RequestBody Actor actor,
            @RequestParam(required = false) Set<Long> movieIds) {
        return actorService.updateActor(id, actor, movieIds);
    }

    // DELETE

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean force) {

        actorService.deleteActor(id, force);
    }

}
