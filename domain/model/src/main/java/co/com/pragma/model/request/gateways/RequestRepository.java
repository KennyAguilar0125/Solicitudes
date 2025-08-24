package co.com.pragma.model.request.gateways;

import co.com.pragma.model.request.Request;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RequestRepository {
    Mono<Request> findById(String idRequest);

    Flux<Request> findAll();

    Mono<Request> save(Request request);

    Mono<Request> findByEmail(String email);

    Mono<Request> findByDocumentNumber(String documentNumber);
}
