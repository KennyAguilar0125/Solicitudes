package co.com.pragma.api.status;

import co.com.pragma.api.dto.StatusDTO;
import co.com.pragma.api.mapper.StatusDTOMapper;
import co.com.pragma.r2dbc.helper.utilities.ValidationHandler;
import co.com.pragma.usecase.status.IStatusUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class StatusHandler {
    private final IStatusUseCase statusUseCase;
    private final StatusDTOMapper statusDTOMapper;
    private final ValidationHandler validationHandler;

    public Mono<ServerResponse> findAll(ServerRequest serverRequest) {
        log.debug("Entra servicio findAll en Estados");
        return statusUseCase.findAll()
                .collectList()
                .flatMap(listStatus -> ServerResponse.ok().bodyValue(statusDTOMapper.toResponseList(listStatus)));
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        log.debug("Entra servicio findById en Estado");

        final String id = request.pathVariable("idEstado");

        return statusUseCase.findById(id)
                .flatMap(user -> ServerResponse.ok().bodyValue(statusDTOMapper.toResponse(user)))
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("Estado {} no encontrada", id);
                    return ServerResponse.notFound().build();
                }));
    }

    public Mono<ServerResponse> save(ServerRequest serverRequest) {
        log.debug("Entra servicio save en Estado");
        return serverRequest.bodyToMono(StatusDTO.class)
                .flatMap(validationHandler::validate)
                .map(statusDTOMapper::toModel)
                .flatMap(statusUseCase::save)
                .map(statusDTOMapper::toResponse)
                .flatMap(requestCreate -> {
                    log.info("Estado Creada: {}", requestCreate.getIdStatus());
                    return ServerResponse.status(HttpStatus.CREATED).bodyValue(requestCreate);
                });
    }
}
