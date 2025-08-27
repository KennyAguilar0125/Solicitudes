package co.com.pragma.r2dbc.impl.request;

import co.com.pragma.model.request.Request;
import co.com.pragma.model.request.gateways.RequestRepository;
import co.com.pragma.r2dbc.entity.RequestEntity;
import co.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class RequestReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        Request,
        RequestEntity,
        String,
        RequestReactiveRepository
        > implements RequestRepository {
    public RequestReactiveRepositoryAdapter(RequestReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Request.class));
    }

    public Mono<Request> findByEmail(String email) {
        return repository.findByEmail(email).map(this::toEntity);
    }

    public Mono<Request> findByDocumentNumber(String documentNumber) {
        return repository.findByDocumentNumber(documentNumber).map(this::toEntity);
    }
}
