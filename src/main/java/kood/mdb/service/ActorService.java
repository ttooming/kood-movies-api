package kood.mdb.service;

//Needed packages
import kood.mdb.entity.Actor; //Package, where we derive our methods
import kood.mdb.repository.ActorRepository;
import org.springframework.stereotype.Service;
//Classes
import java.util.List;

@Service // annotation, which describes the type of code
public class ActorService {

    private ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {// constructor injection
        this.actorRepository = actorRepository;
    }

    // Creating method by saving
    public Actor createActor(Actor actor) {
        return actorRepository.save(actor);
    }

    // Reading method
    public List<Actor> fetchActorList() {
        return actorRepository.findAll();
    }

    // Finding actor by ID
    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Actor not found with ID:" + id));
    }

    // Update method (PATCH)
    public Actor updateActor(Actor updatedActor, Long id) {
        Actor existingActor = getActorById(id);// Finding the final base for update

        // For actor name
        if (updatedActor.getName() != null && !updatedActor.getName().isBlank()) {
            existingActor.setName(updatedActor.getName());
        }
        // For actor's birth date
        if (updatedActor.getBirthDate() != null) {
            existingActor.setBirthDate(updatedActor.getBirthDate());
        }
        return actorRepository.save(existingActor);
    }

    // Delete operation
    public void deleteActor(Long id) {
        Actor actor = getActorById(id);// finding actor from repository by id and saving as Actor in Actor class
        actorRepository.delete(actor); // nothing is returned
    }

}
