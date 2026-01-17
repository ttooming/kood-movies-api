package kood.mdb.entity;

// Object/relational mapping and persistance management
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

//Data management
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonIgnore;

@JsonPropertyOrder({ "id", "name", "birthDate", "movies" })
@Entity
@Table(name = "actors")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // key in API

    @NotBlank(message = "Cannot be blank")
    @Column(nullable = false)
    private String name;

    @Past(message = "Cannot be today or newer")
    @Column(nullable = false) //
    private LocalDate birthDate;// using Java own API for birthdate

    @ManyToMany(mappedBy = "actors") // Movies can have many actors, actors appear in different movies
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>(); // pair of key and name of film, for NPE

    // Could not be inserted with other methods
    protected Actor() {
    }

    // Constructor for containing variables reachable anywhere in the program
    public Actor(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    // Retrieving data
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    // Submitting data
    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

}
