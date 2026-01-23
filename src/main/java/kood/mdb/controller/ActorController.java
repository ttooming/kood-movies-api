package kood.mdb.controller;

import kood.mdb.entity.Actor;
import kood.mdb.service.ActorService;
import kood.mdb.exception.BadRequestException;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor createActor(@RequestBody @Valid Actor actor) {
        return actorService.createActor(actor);
    }

    // READ ALL
    @GetMapping
    public List<Actor> getAllActors() {
        return actorService.fetchActorList();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable Long id) {
        return actorService.getActorById(id);
    }

    // UPDATE (PATCH)
    @PatchMapping("/{id}")
    public Actor updateActor(
            @PathVariable Long id,
            @RequestBody Actor actor,
            @RequestParam(required = false) Set<Long> movieIds) {
        return actorService.updateActor(id, actor, movieIds);
    }

    //DELETE
    
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteActor(
        @PathVariable Long id,
        @RequestParam(defaultValue = "false") boolean force) {

    actorService.deleteActor(id, force);
}

}
