package kood.mdb;

// Spring Booti põhiklassid rakenduse käivitamiseks
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Rakenduse peamine käivitusklass.
// Siit algab kogu Spring Boot API töö.
@SpringBootApplication
public class MdbApplication {

    // Java rakenduse alguspunkt
    public static void main(String[] args) {
        // Käivitab Spring Boot rakenduse ja Tomcati serveri
        SpringApplication.run(MdbApplication.class, args);
    }
}
