package co.com.pragma.usecase.externalService;

import co.com.pragma.model.external.user.UserExternal;
import reactor.core.publisher.Mono;

public interface IExternalServiceUseCase {
    Mono<UserExternal> validateExistDocumentNumber(String documentNumber);
}
