package co.com.pragma.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusEnum {
    PENDING_APPROVAL("Pendiente de revisión");

    private final String description;
}



