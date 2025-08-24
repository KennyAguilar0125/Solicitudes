package co.com.pragma.usecase.request;

import co.com.pragma.model.request.Request;
import co.com.pragma.model.request.gateways.RequestRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RequestUseCase implements IRequestUseCase {

    private final RequestRepository requestRepository;

    public Mono<Request> findById(String idRequest) {
        return requestRepository.findById(idRequest);
    }

    public Flux<Request> findAll() {
        return requestRepository.findAll();
    }

    public Mono<Request> save(Request user) {
        return requestRepository.save(user);
    }

    public Mono<Request> findByEmail(String email) {
        return requestRepository.findByEmail(email);
    }

    public Mono<Request> findByDocumentNumber(String documentNumber) {
        return requestRepository.findByDocumentNumber(documentNumber);
    }
}
