package co.com.pragma.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class StatusDTO {

    private String idStatus;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String name;
    @NotBlank(message = "no puede estar vacio o nulo")
    private String description;
}
