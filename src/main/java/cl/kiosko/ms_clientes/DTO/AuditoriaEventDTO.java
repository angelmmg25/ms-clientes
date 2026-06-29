package cl.kiosko.ms_clientes.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditoriaEventDTO {

    private String entidad;
    private String accion;
    private String usuario;
    private String estado;
    private String detalle;
}