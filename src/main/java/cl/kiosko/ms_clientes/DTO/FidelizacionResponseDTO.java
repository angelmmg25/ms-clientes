package cl.kiosko.ms_clientes.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FidelizacionResponseDTO {

    private Long id;

    private int puntosAcumulados;

    private Long clienteId;

    private String nombreCliente;
}