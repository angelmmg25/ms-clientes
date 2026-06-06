package cl.kiosko.ms_clientes.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteResponseDTO {

    private Long id;

    private String nombre;

    private String rut;

    private String email;
}
