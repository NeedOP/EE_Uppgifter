package se.eli.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class DuckController {

    private final DuckService duckService;

    public DuckController(DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping("/duck")
    public Mono<ResponseEntity<Duck>> getDuck() {
        return duckService
                .getRandomDuck()
                .map(ResponseEntity::ok);
    }
}
