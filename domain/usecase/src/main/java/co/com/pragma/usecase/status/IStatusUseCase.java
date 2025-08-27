package co.com.pragma.usecase.status;

import co.com.pragma.model.status.Status;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IStatusUseCase {
    Mono<Status> findById(String idStatus);

    Mono<Status> findByName(String name);

    Flux<Status> findAll();

    Mono<Status> save(Status status);
}
