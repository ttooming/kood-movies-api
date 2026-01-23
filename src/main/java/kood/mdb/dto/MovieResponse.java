package kood.mdb.dto;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MovieResponse {

    private Long id;
    @NotBlank(message = "Movie title cannot be blank")
    private String title;
    @NotNull(message = "Release year is required")
    private Integer releaseYear;
    @NotNull(message = "Duration is required")
    private Integer duration;

    private Set<GenreDto> genres;
    private Set<ActorDto> actors;

    public MovieResponse(Long id,
            String title,
            Integer releaseYear,
            Integer duration,
            Set<GenreDto> genres,
            Set<ActorDto> actors) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.genres = genres;
        this.actors = actors;
    }

    public Long getId() {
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

    public Set<GenreDto> getGenres() {
        return genres;
    }

    public Set<ActorDto> getActors() {
        return actors;
    }
}
