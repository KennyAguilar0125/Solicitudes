package co.com.pragma.api;

import co.com.pragma.api.dto.LoanTypeDTO;
import co.com.pragma.api.dto.RequestDTO;
import co.com.pragma.api.dto.StatusDTO;
import co.com.pragma.api.loantype.LoanTypeHandler;
import co.com.pragma.api.request.RequestHandler;
import co.com.pragma.api.status.StatusHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@RequiredArgsConstructor
public class RouterRest {

    private final RequestHandler requestHandler;
    private final StatusHandler statusHandler;
    private final LoanTypeHandler loanTypeHandler;

    @Bean
    @RouterOperations
            ({
                    @RouterOperation(
                            path = "/api/v1/solicitud",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = RequestHandler.class,
                            beanMethod = "findAll",

                            operation = @Operation(
                                    operationId = "findAll",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae todos las solicitudes registrados.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = RequestDTO.class
                                                    ))
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/solicitud/{idSolicitud}",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = RequestHandler.class,
                            beanMethod = "findById",

                            operation = @Operation(
                                    operationId = "findById",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae una solicitud por id.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = RequestDTO.class
                                                    ))
                                            ),
                                            @ApiResponse(
                                                    responseCode = "404",
                                                    description = "no se encontro solicitud por id"
                                            )
                                    },
                                    parameters = {
                                            @Parameter(
                                                    in = ParameterIn.PATH,
                                                    name = "idSolicitud"
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/solicitud",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.POST,
                            beanClass = RequestHandler.class,
                            beanMethod = "save",

                            operation = @Operation(
                                    operationId = "save",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "Se guardo correctamente",
                                                    content = @Content(schema = @Schema(
                                                            implementation = RequestDTO.class
                                                    ))
                                            )
                                    },
                                    requestBody = @RequestBody(
                                            content = @Content(schema = @Schema(
                                                    implementation = RequestDTO.class
                                            )
                                            )
                                    )
                            )
                    ),
                    //Estado
                    @RouterOperation(
                            path = "/api/v1/estado",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = StatusHandler.class,
                            beanMethod = "findAll",

                            operation = @Operation(
                                    operationId = "findAll",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae todos las estados registrados.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = StatusDTO.class
                                                    ))
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/estado/{idEstado}",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = StatusHandler.class,
                            beanMethod = "findById",

                            operation = @Operation(
                                    operationId = "findById",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae una estado por id.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = StatusDTO.class
                                                    ))
                                            ),
                                            @ApiResponse(
                                                    responseCode = "404",
                                                    description = "no se encontro estado por id"
                                            )
                                    },
                                    parameters = {
                                            @Parameter(
                                                    in = ParameterIn.PATH,
                                                    name = "idEstado"
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/estado",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.POST,
                            beanClass = StatusHandler.class,
                            beanMethod = "save",

                            operation = @Operation(
                                    operationId = "save",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "Se guardo correctamente",
                                                    content = @Content(schema = @Schema(
                                                            implementation = StatusDTO.class
                                                    ))
                                            )
                                    },
                                    requestBody = @RequestBody(
                                            content = @Content(schema = @Schema(
                                                    implementation = StatusDTO.class
                                            )
                                            )
                                    )
                            )
                    ),
                    //Tipo prestamo
                    @RouterOperation(
                            path = "/api/v1/tipoPrestamo",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = LoanTypeHandler.class,
                            beanMethod = "findAll",

                            operation = @Operation(
                                    operationId = "findAll",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae todos los tipo de Prestamo registrados.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = LoanTypeDTO.class
                                                    ))
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/tipoPrestamo/{idTipoPrestamo}",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.GET,
                            beanClass = LoanTypeHandler.class,
                            beanMethod = "findById",

                            operation = @Operation(
                                    operationId = "findById",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "trae una tipo de Prestamo por id.",
                                                    content = @Content(schema = @Schema(
                                                            implementation = LoanTypeDTO.class
                                                    ))
                                            ),
                                            @ApiResponse(
                                                    responseCode = "404",
                                                    description = "no se encontro tipo de Prestamo por id"
                                            )
                                    },
                                    parameters = {
                                            @Parameter(
                                                    in = ParameterIn.PATH,
                                                    name = "idTipoPrestamo"
                                            )
                                    }
                            )
                    ),
                    @RouterOperation(
                            path = "/api/v1/tipoPrestamo",
                            produces = {
                                    MediaType.APPLICATION_JSON_VALUE
                            },
                            method = RequestMethod.POST,
                            beanClass = LoanTypeHandler.class,
                            beanMethod = "save",

                            operation = @Operation(
                                    operationId = "save",
                                    responses = {
                                            @ApiResponse(
                                                    responseCode = "200",
                                                    description = "Se guardo correctamente",
                                                    content = @Content(schema = @Schema(
                                                            implementation = LoanTypeDTO.class
                                                    ))
                                            )
                                    },
                                    requestBody = @RequestBody(
                                            content = @Content(schema = @Schema(
                                                    implementation = LoanTypeDTO.class
                                            )
                                            )
                                    )
                            )
                    )
            })
    public RouterFunction<ServerResponse> routerFunction() {
        return route(GET("/api/v1/solicitud"), requestHandler::findAll)
                .andRoute(GET("/api/v1/solicitud/{idSolicitud}"), requestHandler::findById)
                .andRoute(POST("/api/v1/solicitud"), requestHandler::save)
                //Estado
                .andRoute(GET("/api/v1/estado"), statusHandler::findAll)
                .andRoute(GET("/api/v1/estado/{idEstado}"), statusHandler::findById)
                .andRoute(POST("/api/v1/estado"), statusHandler::save)
                //Tipo prestamo
                .andRoute(GET("/api/v1/tipoPrestamo"), loanTypeHandler::findAll)
                .andRoute(GET("/api/v1/tipoPrestamo/{idTipoPrestamo}"), loanTypeHandler::findById)
                .andRoute(POST("/api/v1/tipoPrestamo"), loanTypeHandler::save);
    }
}
