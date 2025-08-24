package co.com.pragma.r2dbc.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("solicitud")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column("id_solicitud")
    private String idRequest;

    @Column("numero_documento")
    private String documentNumber;

    @Column("correo_electronico")
    private String email;

    @Column("monto")
    private BigDecimal amount;

    @Column("plazo")
    private Integer term;

    @Column("id_estado")
    private String idStatus;

    @Column("id_tipo_prestamo")
    private String idLoanType;
}
