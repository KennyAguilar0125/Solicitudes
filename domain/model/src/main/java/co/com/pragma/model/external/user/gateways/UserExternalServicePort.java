package co.com.pragma.model.external.user.gateways;

import co.com.pragma.model.external.user.UserExternal;
import reactor.core.publisher.Mono;


public interface UserExternalServicePort {
    Mono<UserExternal> getUserByDocument(String servicePath);
}
