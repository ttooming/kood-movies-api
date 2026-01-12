package kood.mdb.repository;

import java.util.List; //mutable array of variables
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; //spring's own repo
import kood.mdb.entity.Genre;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
    List<Genre> findByNameContainingIgnoreCase(String name);

}
