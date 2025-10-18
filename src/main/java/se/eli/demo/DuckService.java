package se.eli.demo;

import reactor.core.publisher.Mono;

public interface DuckService {
    Mono<Duck> getRandomDuck();
}
