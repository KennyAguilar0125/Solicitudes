package co.com.pragma.usecase.status;

import co.com.pragma.model.status.Status;
import co.com.pragma.model.status.gateways.StatusRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class StatusUseCase implements IStatusUseCase {
    private final StatusRepository statusRepository;

    public Mono<Status> findById(String idStatus) {
        return statusRepository.findById(idStatus);
    }

    public Mono<Status> findByName(String name) {
        return statusRepository.findByName(name);
    }

    public Flux<Status> findAll() {
        return statusRepository.findAll();
    }

    public Mono<Status> save(Status status) {
        return statusRepository.save(status);
    }
}
