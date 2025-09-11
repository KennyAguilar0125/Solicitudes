package co.com.pragma.r2dbc.impl.externalClient.user;

import co.com.pragma.model.external.user.UserExternal;
import co.com.pragma.model.external.user.gateways.UserExternalServicePort;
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
public class UserExternalServiceAdapter implements UserExternalServicePort {

    @Value("${external.service.base-url}")
    private String baseUrl;

    private final WebClient.Builder webClientBuilder;

    @Override
    public Mono<UserExternal> getUserByDocument(String document) {

        return webClientBuilder.build()
                .get()
                .uri(UriComponentsBuilder.fromUriString(baseUrl).path("/api/v1/usuarios/findByDocumentNumber/" + document).build().toUri())
                .retrieve()
                .bodyToMono(UserExternal.class)
                .doOnError(error -> {
                    log.error("Error calling external service: {}", error.getMessage());
                });
    }
}
