package kood.mdb.repository;

import java.util.List; //our mutable array
import org.springframework.stereotype.Repository; //spring's own repository
import org.springframework.data.jpa.repository.JpaRepository;// extension of normal repository
import kood.mdb.entity.Actor;// getting the details of each a

@Repository // setting up overriding repo of actors
public interface ActorRepository extends JpaRepository<Actor, Long> { // long being our key in database
    List<Actor> findByNameContainingIgnoreCase(String name); // partial match and case insensitive
}
