package co.com.pragma.model.status;

import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Status {
    private String idStatus;
    private String name;
    private String description;
}
