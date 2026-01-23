package kood.mdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import kood.mdb.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // SEARCH (see võib jääda List-iks, kuna seda ei page'ita)
    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // PAGINATIONIGA FILTERID
    Page<Movie> findByReleaseYear(Integer releaseYear, Pageable pageable);

    Page<Movie> findByActors_Id(Long actorId, Pageable pageable);

    Page<Movie> findByGenres_Id(Long genreId, Pageable pageable);
}
