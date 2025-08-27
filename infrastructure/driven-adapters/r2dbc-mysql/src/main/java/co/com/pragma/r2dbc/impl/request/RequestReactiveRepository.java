package co.com.pragma.r2dbc.impl.request;

import co.com.pragma.r2dbc.entity.RequestEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface RequestReactiveRepository extends ReactiveCrudRepository<RequestEntity, String>, ReactiveQueryByExampleExecutor<RequestEntity> {

    Mono<RequestEntity> findByEmail(String email);
    Mono<RequestEntity> findByDocumentNumber(String documentNumber);
}
