package co.com.pragma.api.loantype;

import co.com.pragma.api.dto.LoanTypeDTO;
import co.com.pragma.api.mapper.LoanTypeDTOMapper;
import co.com.pragma.r2dbc.helper.utilities.ValidationHandler;
import co.com.pragma.usecase.loantype.ILoanTypeUseCase;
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
public class LoanTypeHandler {
    private final ILoanTypeUseCase loanTypeUseCase;
    private final LoanTypeDTOMapper loanTypeDTOMapper;
    private final ValidationHandler validationHandler;

    public Mono<ServerResponse> findAll(ServerRequest serverRequest) {
        log.debug("Entra servicio findAll en Tipo de prestamo");
        return loanTypeUseCase.findAll()
                .collectList()
                .flatMap(listStatus -> ServerResponse.ok().bodyValue(loanTypeDTOMapper.toResponseList(listStatus)));
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        log.debug("Entra servicio findById en Tipo de prestamo");

        final String id = request.pathVariable("idTipoPrestamo");

        return loanTypeUseCase.findById(id)
                .flatMap(user -> ServerResponse.ok().bodyValue(loanTypeDTOMapper.toResponse(user)))
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("Tipo de prestamo {} no encontrada", id);
                    return ServerResponse.notFound().build();
                }));
    }

    public Mono<ServerResponse> save(ServerRequest serverRequest) {
        log.debug("Entra servicio save en Tipo de prestamo");
        return serverRequest.bodyToMono(LoanTypeDTO.class)
                .flatMap(validationHandler::validate)
                .map(loanTypeDTOMapper::toModel)
                .flatMap(loanTypeUseCase::save)
                .map(loanTypeDTOMapper::toResponse)
                .flatMap(requestCreate -> {
                    log.info("Tipo de prestamo Creada: {}", requestCreate.getIdLoanType());
                    return ServerResponse.status(HttpStatus.CREATED).bodyValue(requestCreate);
                });
    }
}
