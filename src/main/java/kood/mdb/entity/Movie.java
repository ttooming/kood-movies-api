package kood.mdb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;

@Entity // data structure
@Table(name = "movies")
public class Movie {
    // Table, which owns all the connections
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be empty")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "Release year cannot be empty")
    @Min(value = 1888)
    @Column(nullable = false)
    private Integer releaseYear;

    @NotNull
    @Min(value = 1, message = "Duration must be")
    @Column(nullable = false)
    private Integer duration;

    // Movies main logic
    @ManyToMany // Genres are portrayed in movies, movies divide to genres
    @JoinTable(name = "movie_genres", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "genre_id"))

    private Set<Genre> genres = new HashSet<>();

    @ManyToMany // Actors appear in movies, movies comprise of actors
    @JoinTable(name = "movie_actors", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "actor_id"))

    private Set<Actor> actors = new HashSet<>();

    protected Movie() {
    }

    public Movie(String title, Integer releaseYear, Integer duration) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
    }

    // Retrieving data
    public Long getID() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public Integer getDuration() {
        return duration;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public Set<Actor> getActors() {
        return actors;
    }

    // Submitting data
    public void setTitle(String title) {
        this.title = title;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
