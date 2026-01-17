package kood.mdb.entity;

// Object/relational mapping and persistance management
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;// Non-JPA or SpringBoot API
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonIgnore;

@JsonPropertyOrder({ "id", "name" })
@Entity
@Table(name = "genres")
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // key in API

    @NotBlank(message = "Cannot be empty")
    @Column(nullable = false) // cannot be empty
    private String name;

    @ManyToMany(mappedBy = "genres") // Movies can be part of multible genres, genres comprise of movies
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>(); // pair of key and name of film

    protected Genre() {
    }

    // Constructor for containing variables reachable anywhere in the program
    public Genre(String name) {
        this.name = name;
    }

    // Retrieving data
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    // Submitting data
    public void setName(String name) {
        this.name = name;
    }
}
