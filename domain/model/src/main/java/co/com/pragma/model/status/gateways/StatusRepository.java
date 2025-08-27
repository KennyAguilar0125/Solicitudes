package co.com.pragma.model.status.gateways;

import co.com.pragma.model.status.Status;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StatusRepository {
    Mono<Status> findById(String idStatus);

    Mono<Status> findByName(String name);

    Flux<Status> findAll();

    Mono<Status> save(Status status);
}
