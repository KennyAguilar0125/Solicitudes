package co.com.pragma.usecase.loantype;

import co.com.pragma.model.loantype.LoanType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ILoanTypeUseCase {
    Mono<LoanType> findById(String idLoanType);

    Mono<LoanType> findByName(String name);

    Flux<LoanType> findAll();

    Mono<LoanType> save(LoanType loanType);
}
