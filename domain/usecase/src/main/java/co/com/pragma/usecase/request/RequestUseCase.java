package co.com.pragma.usecase.request;

import co.com.pragma.model.exception.RecordNotFoundException;
import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.request.Request;
import co.com.pragma.model.request.gateways.RequestRepository;
import co.com.pragma.usecase.enums.StatusEnum;
import co.com.pragma.usecase.loantype.ILoanTypeUseCase;
import co.com.pragma.usecase.status.IStatusUseCase;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RequestUseCase implements IRequestUseCase {

    private final RequestRepository requestRepository;
    private final IStatusUseCase statusUseCase;
    private final ILoanTypeUseCase loanTypeUseCase;

    public Mono<Request> findById(String idRequest) {
        return requestRepository.findById(idRequest);
    }

    public Flux<Request> findAll() {
        return requestRepository.findAll();
    }

    public Mono<Request> save(Request request) {
        Mono<Request> requestWithStatus = Mono.just(request);

        if (request.getIdLoanType() != null) {
            Mono<LoanType> loanExist = loanTypeUseCase.findById(request.getIdLoanType())
                    .switchIfEmpty(Mono.error(new RecordNotFoundException("tipo de préstamo", request.getIdLoanType())));

            requestWithStatus = loanExist.flatMap(loanType -> {
                if (request.getIdRequest() == null && request.getIdStatus() == null) {
                    return statusUseCase.findByName(StatusEnum.PENDING_APPROVAL.getDescription())
                            .map(status -> {
                                request.setIdStatus(status.getIdStatus()); // Asignamos el id del status encontrado
                                return request;
                            });
                } else {
                    return statusUseCase.findById(request.getIdStatus())
                            .switchIfEmpty(Mono.error(new RecordNotFoundException("estado", request.getIdStatus())))
                            .then(Mono.just(request));
                }
            });
        }

        return requestWithStatus.flatMap(requestRepository::save);
    }

    public Mono<Request> findByEmail(String email) {
        return requestRepository.findByEmail(email);
    }

    public Mono<Request> findByDocumentNumber(String documentNumber) {
        return requestRepository.findByDocumentNumber(documentNumber);
    }
}
