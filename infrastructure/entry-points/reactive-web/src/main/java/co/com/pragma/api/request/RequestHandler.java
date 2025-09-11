package co.com.pragma.api.request;

import co.com.pragma.api.dto.RequestDTO;
import co.com.pragma.api.mapper.RequestDTOMapper;
import co.com.pragma.r2dbc.helper.utilities.ValidationHandler;
import co.com.pragma.usecase.request.IRequestUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class RequestHandler {
    private final IRequestUseCase requestUseCase;
    private final RequestDTOMapper applicationDTOMapper;
    private final ValidationHandler validationHandler;

    public Mono<ServerResponse> findAll(ServerRequest serverRequest) {
        log.debug("Entra servicio findAll en Solicitud");
        return requestUseCase.findAll()
                .collectList()
                .flatMap(listRequest -> ServerResponse.ok().bodyValue(applicationDTOMapper.toResponseList(listRequest)));
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        log.debug("Entra servicio findById en Solicitud");

        final String id = request.pathVariable("idSolicitud");

        return requestUseCase.findById(id)
                .flatMap(user -> ServerResponse.ok().bodyValue(applicationDTOMapper.toResponse(user)))
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("Solicitud {} no encontrada", id);
                    return ServerResponse.notFound().build();
                }));
    }

    public Mono<ServerResponse> save(ServerRequest serverRequest) {
        log.debug("Entra servicio save en Solicitud");

        Mono<String> subMono = ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .map(Authentication::getName);

        return serverRequest.bodyToMono(RequestDTO.class)
                .flatMap(validationHandler::validate)
                .flatMap(requestDTO -> subMono.flatMap(sub -> {
                    log.info("Solicitud Creada con sub: {}", sub);
                    if (sub.equals(requestDTO.getEmail())) {
                        return Mono.just(requestDTO);
                    } else {
                        return Mono.error(new IllegalArgumentException("El sub no coincide con el email"));
                    }
                }))
                .map(applicationDTOMapper::toModel)
                .flatMap(requestUseCase::save)
                .map(applicationDTOMapper::toResponse)
                .flatMap(requestCreate -> {
                    log.info("Solicitud Creada");
                    return ServerResponse.status(HttpStatus.CREATED).bodyValue(requestCreate);
                });
    }
}
