package co.com.pragma.model.request;

import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Request {
    private String idRequest;
    private String documentNumber;
    private String email;
    private BigDecimal amount;
    private Integer term;
    private String idStatus;
    private String idLoanType;
}
