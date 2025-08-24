package co.com.pragma.api.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RequestDTO {
    private String idRequest;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String documentNumber;
    @NotBlank(message = "no puede estar vacio o nulo")
    @Email(message = "debe tener formato valido")
    private String email;
    @Digits(integer = 15, fraction = 0, message = "Formato de monto inválido")
    private BigDecimal amount;
    @Digits(integer = 5, fraction = 0, message = "Formato de plazo inválido")
    private Integer term;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String idStatus;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String idLoanType;
}
