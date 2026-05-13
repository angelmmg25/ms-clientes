package cl.kiosko.ms_clientes.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FidelizacionDTO {

    @Min(value = 0, message = "Los puntos no pueden ser negativos")
    private int puntosAcumulados;

    @NotNull(message = "El clienteId es obligatorio")
    private Long clienteId;
}