package co.com.pragma.model.common;

import reactor.core.publisher.Mono;

/**
 * Puerto para la comunicación con microservicios externos
 */
public interface ExternalServicePort {
    
    /**
     * Realiza una petición a un microservicio externo
     * @param body los datos de la petición
     * @return respuesta del microservicio externo
     */
    <T, R> Mono<R> postExternalService(String servicePath, T body, Class<R> responseType);
    
    /**
     * Realiza una petición GET a un microservicio externo
     * @param servicePath la ruta del servicio
     * @param responseType el tipo de respuesta esperado
     * @return respuesta del microservicio externo
     */
    <R> Mono<R> getExternalService(String servicePath, Class<R> responseType);
}
