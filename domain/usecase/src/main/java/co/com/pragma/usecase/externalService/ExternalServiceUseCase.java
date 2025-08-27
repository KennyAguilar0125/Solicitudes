package co.com.pragma.usecase.externalService;

import co.com.pragma.model.common.ExternalServicePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ExternalServiceUseCase implements IExternalServiceUseCase{

    private final ExternalServicePort externalServicePort;

    public Mono<UserExternalDTO> validateExistDocumentNumber(String documentNumber) {
        // Llama al servicio externo
        return externalServicePort.getExternalService(
                "/api/v1/usuarios/findByDocumentNumber/" + documentNumber,
                UserExternalDTO.class
        );
    }
}
