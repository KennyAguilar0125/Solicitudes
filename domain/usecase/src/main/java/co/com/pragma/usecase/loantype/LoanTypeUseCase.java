package co.com.pragma.usecase.loantype;

import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class LoanTypeUseCase implements ILoanTypeUseCase {
    private final LoanTypeRepository loanTypeRepository;

    public Mono<LoanType> findById(String idLoanType) {
        return loanTypeRepository.findById(idLoanType);
    }

    public Mono<LoanType> findByName(String name) {
        return loanTypeRepository.findByName(name);
    }

    public Flux<LoanType> findAll() {
        return loanTypeRepository.findAll();
    }

    public Mono<LoanType> save(LoanType loanType) {
        return loanTypeRepository.save(loanType);
    }
}
