package co.com.pragma.r2dbc;

import co.com.pragma.model.request.Request;
import co.com.pragma.r2dbc.entity.RequestEntity;
import co.com.pragma.r2dbc.impl.request.RequestReactiveRepository;
import co.com.pragma.r2dbc.impl.request.RequestReactiveRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ApplicationReactiveRepositoryAdapterTest {
    // TODO: change four you own tests

    @InjectMocks
    RequestReactiveRepositoryAdapter repositoryAdapter;

    @Mock
    RequestReactiveRepository repository;

    @Mock
    ObjectMapper mapper;

    UUID uuid = UUID.randomUUID();
    UUID uuid2 = UUID.randomUUID();
    LocalDate date = LocalDate.of(1999, 1, 25);
    BigDecimal salary = BigDecimal.TEN;

    private final RequestEntity applicationEntity = RequestEntity.builder()
            .idRequest(uuid.toString())
            .documentNumber("1234")
            .email("correo@gmail.com")
            .amount(salary)
            .term(12)
            .idStatus(uuid2.toString())
            .idLoanType(uuid2.toString())
            .build();

    private final Request user = Request.builder()
            .idRequest(uuid.toString())
            .documentNumber("1234")
            .email("correo@gmail.com")
            .amount(salary)
            .term(12)
            .idStatus(uuid2.toString())
            .idLoanType(uuid2.toString())
            .build();

    @Test
    void shouldFindById() {

        when(mapper.map(applicationEntity, Request.class)).thenReturn(user);

        when(repository.findById(uuid.toString())).thenReturn(Mono.just(applicationEntity));

        Mono<Request> result = repositoryAdapter.findById(uuid.toString());

        StepVerifier.create(result)
                .expectNextMatches(t -> t.getIdRequest().equals(uuid.toString())
                        && t.getDocumentNumber().equals("1234"))
                .verifyComplete();
    }

    @Test
    void shouldFindAll() {
        when(mapper.map(applicationEntity, Request.class)).thenReturn(user);
        when(repository.findAll()).thenReturn(Flux.just(applicationEntity));

        Flux<Request> result = repositoryAdapter.findAll();

        StepVerifier.create(result)
                .expectNext(user)
                .verifyComplete();
    }

    @Test
    void shouldSave() {
        when(mapper.map(applicationEntity, Request.class)).thenReturn(user);
        when(mapper.map(user, RequestEntity.class)).thenReturn(applicationEntity);
        when(repository.save(applicationEntity)).thenReturn(Mono.just(applicationEntity));

        Mono<Request> result = repositoryAdapter.save(user);

        StepVerifier.create(result)
                .expectNext(user)
                .verifyComplete();
    }

    @Test
    void shouldFindByEmail() {

        when(mapper.map(applicationEntity, Request.class)).thenReturn(user);
        when(repository.findByEmail("correo@gmail.com")).thenReturn(Mono.just(applicationEntity));

        Mono<Request> result = repositoryAdapter.findByEmail("correo@gmail.com");

        StepVerifier.create(result)
                .expectNextMatches(t -> t.getIdRequest().equals(uuid.toString())
                        && t.getEmail().equals("correo@gmail.com"))
                .verifyComplete();
    }

    @Test
    void shouldFindByDocumentNumber() {

        when(mapper.map(applicationEntity, Request.class)).thenReturn(user);
        when(repository.findByDocumentNumber("1234")).thenReturn(Mono.just(applicationEntity));

        Mono<Request> result = repositoryAdapter.findByDocumentNumber("1234");

        StepVerifier.create(result)
                .expectNextMatches(t -> t.getIdRequest().equals(uuid.toString())
                        && t.getDocumentNumber().equals("1234"))
                .verifyComplete();
    }
}
