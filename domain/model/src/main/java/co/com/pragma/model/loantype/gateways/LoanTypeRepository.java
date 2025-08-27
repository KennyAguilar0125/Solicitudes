package co.com.pragma.model.loantype.gateways;

import co.com.pragma.model.loantype.LoanType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LoanTypeRepository {
    Mono<LoanType> findById(String idLoanType);

    Mono<LoanType> findByName(String name);

    Flux<LoanType> findAll();

    Mono<LoanType> save(LoanType loanType);
}
