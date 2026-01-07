package kood.mdb;

// Spring Web annotatsioonid HTTP päringute jaoks
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Lihtne controller, et kontrollida,
// kas rakendus käivitub ja vastab brauserist
@RestController
public class HelloController {

    // Kui avada brauseris http://localhost:8080/
    // siis käivitatakse see meetod
    @GetMapping("/")
    public String hello() {
        // Tagastab lihtsa teksti,
// et veenduda, et Movie API töötab
        return "Hello World 👋 Movie API töötab";
    }
}
