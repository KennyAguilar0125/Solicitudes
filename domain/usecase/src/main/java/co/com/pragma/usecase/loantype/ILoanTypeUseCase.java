package co.com.pragma.usecase.loantype;

import co.com.pragma.model.loantype.LoanType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ILoanTypeUseCase {
    Mono<LoanType> findById(String idLoanType);

    Flux<LoanType> findAll();

    Mono<LoanType> save(LoanType loanType);
}
