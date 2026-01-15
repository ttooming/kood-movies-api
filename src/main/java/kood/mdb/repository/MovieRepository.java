package kood.mdb.repository;

import java.util.List; //our mutable array
import org.springframework.stereotype.Repository; //spring's own repository
import org.springframework.data.jpa.repository.JpaRepository;
import kood.mdb.entity.Movie;// getting the details of each variable

@Repository // setting up overriding repo of movies
public interface MovieRepository extends JpaRepository<Movie, Long> { // long being our key in database
    List<Movie> findByTitleContainingIgnoreCase(String title);

    List<Movie> findByReleaseYear(Integer releaseYear); // constants suitable for databases

    List<Movie> findByActors_Id(Long actor_Id);

    List<Movie> findByGenres_Id(Long genre_id);
}
