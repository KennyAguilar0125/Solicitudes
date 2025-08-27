package co.com.pragma.usecase.externalService;

import reactor.core.publisher.Mono;

public interface IExternalServiceUseCase {
    Mono<UserExternalDTO> validateExistDocumentNumber(String documentNumber);
}
