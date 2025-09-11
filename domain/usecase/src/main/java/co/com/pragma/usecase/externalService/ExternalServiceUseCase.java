package co.com.pragma.usecase.externalService;

import co.com.pragma.model.external.user.UserExternal;
import co.com.pragma.model.external.user.gateways.UserExternalServicePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ExternalServiceUseCase implements IExternalServiceUseCase {

    private final UserExternalServicePort externalServicePort;

    public Mono<UserExternal> validateExistDocumentNumber(String documentNumber) {
        // Llama al servicio externo
        return externalServicePort.getUserByDocument(
                documentNumber
        );
    }
}
