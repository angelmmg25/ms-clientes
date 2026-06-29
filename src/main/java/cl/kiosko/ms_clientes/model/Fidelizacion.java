package cl.kiosko.ms_clientes.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "fidelizaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fidelizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fidelizacion")
    private Long id;

    @Min(value = 0, message = "Los puntos acumulados no pueden ser negativos")
    @Column(name = "puntos_acumulados", nullable = false)
    private int puntosAcumulados;

    @NotNull(message = "El cliente es obligatorio")
    @OneToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    @JsonBackReference
    private Cliente cliente;
}