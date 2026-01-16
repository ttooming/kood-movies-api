package kood.mdb.service;

import kood.mdb.entity.Actor;
import kood.mdb.exception.BadRequestException;
import kood.mdb.exception.ResourceNotFoundException;
import kood.mdb.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // CREATE
    public Actor createActor(Actor actor) {
        if (actor == null || actor.getName() == null || actor.getName().isBlank()) {
            throw new BadRequestException("Actor name must be provided");
        }
        return actorRepository.save(actor);
    }

    // READ ALL
    public List<Actor> fetchActorList() {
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

    // UPDATE (PATCH)
    public Actor updateActor(Actor updatedActor, Long id) {
        Actor existingActor = getActorById(id);

        if (updatedActor.getName() != null && !updatedActor.getName().isBlank()) {
            existingActor.setName(updatedActor.getName());
        }

        if (updatedActor.getBirthDate() != null) {
            existingActor.setBirthDate(updatedActor.getBirthDate());
        }

        return actorRepository.save(existingActor);
    }

    // DELETE
    public void deleteActor(Long id) {
        Actor actor = getActorById(id);
        actorRepository.delete(actor);
    }
}
