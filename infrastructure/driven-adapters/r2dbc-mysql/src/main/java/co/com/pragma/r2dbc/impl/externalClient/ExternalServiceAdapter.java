package co.com.pragma.r2dbc.impl.externalClient;

import co.com.pragma.model.common.ExternalServicePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExternalServiceAdapter implements ExternalServicePort {

    @Value("${external.service.base-url}")
    private String baseUrl;

    private final WebClient.Builder webClientBuilder;

    @Override
    public <T, R> Mono<R> postExternalService(String servicePath, T body, Class<R> responseType) {
        return
                webClientBuilder.build()
                        .post()
                        .uri(baseUrl + servicePath)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(responseType)
                        .doOnError(error -> log.error("Error calling external service: {}", error.getMessage()));
    }

    @Override
    public <R> Mono<R> getExternalService(String servicePath, Class<R> responseType) {
        return webClientBuilder.build()
                .get()
                .uri(UriComponentsBuilder.fromUriString(baseUrl).path(servicePath).build().toUri())
                .retrieve()
                .bodyToMono(responseType)
                .doOnError(error -> {
                    log.error("Error calling external service: {}", error.getMessage());
                });
    }
}
