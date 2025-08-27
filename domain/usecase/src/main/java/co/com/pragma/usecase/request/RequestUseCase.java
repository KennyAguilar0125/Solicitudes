package co.com.pragma.usecase.request;

import co.com.pragma.enums.StatusEnum;
import co.com.pragma.model.exception.RecordNotFoundException;
import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.request.Request;
import co.com.pragma.model.request.gateways.RequestRepository;
import co.com.pragma.usecase.externalService.IExternalServiceUseCase;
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
    private final IExternalServiceUseCase externalServiceUseCase;

    public Mono<Request> findById(String idRequest) {
        return requestRepository.findById(idRequest);
    }

    public Flux<Request> findAll() {
        return requestRepository.findAll();
    }

    public Mono<Request> findByEmail(String email) {
        return requestRepository.findByEmail(email);
    }

    public Mono<Request> findByDocumentNumber(String documentNumber) {
        return requestRepository.findByDocumentNumber(documentNumber);
    }


    public Mono<Request> save(Request request) {
        return validateRequest(request)
                .flatMap(this::setStatusIfNew)
                .flatMap(requestRepository::save);
    }

    private Mono<Request> validateRequest(Request request) {
        return Mono.just(request)
                .flatMap(this::validateDocumentNumber)
                .flatMap(this::validateLoanType);
    }

    private Mono<Request> validateDocumentNumber(Request request) {
        if (request.getDocumentNumber() == null || request.getDocumentNumber().isEmpty()) {
            return Mono.error(new RecordNotFoundException("Usuario", null));
        }

        return externalServiceUseCase.validateExistDocumentNumber(request.getDocumentNumber())
                .switchIfEmpty(Mono.error(new RecordNotFoundException("Usuario", request.getDocumentNumber())))
                .thenReturn(request);
    }

    private Mono<Request> validateLoanType(Request request) {
        if (request.getIdLoanType() == null) {
            return Mono.error(new RecordNotFoundException("tipo de préstamo", null));
        }

        return loanTypeUseCase.findById(request.getIdLoanType())
                .switchIfEmpty(Mono.error(new RecordNotFoundException("tipo de préstamo", request.getIdLoanType())))
                .thenReturn(request);
    }

    private Mono<Request> setStatusIfNew(Request request) {
        if (request.getIdRequest() != null || request.getIdStatus() != null) {
            // Validar que el status exista si fue proporcionado
            if (request.getIdStatus() != null) {
                return statusUseCase.findById(request.getIdStatus())
                        .switchIfEmpty(Mono.error(new RecordNotFoundException("estado", request.getIdStatus())))
                        .thenReturn(request);
            }
            return Mono.just(request);
        }

        // Es una nueva solicitud, asignar status PENDING_APPROVAL
        return statusUseCase.findByName(StatusEnum.PENDING_APPROVAL.getDescription())
                .switchIfEmpty(Mono.error(new RecordNotFoundException("estado", StatusEnum.PENDING_APPROVAL.getDescription())))
                .map(status -> {
                    request.setIdStatus(status.getIdStatus());
                    return request;
                });
    }
}
