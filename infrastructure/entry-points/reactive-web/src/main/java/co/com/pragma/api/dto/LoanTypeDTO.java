package co.com.pragma.api.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanTypeDTO {

    private String idLoanType;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String name;
    @Digits(integer = 15, fraction = 0, message = "Formato de monto monimo")
    private BigDecimal minAmount;
    @Digits(integer = 15, fraction = 0, message = "Formato de monto maximo")
    private BigDecimal maxAmount;
    @Digits(integer = 5, fraction = 2, message = "Formato de tasa interes")
    private Double interestRate;
}
