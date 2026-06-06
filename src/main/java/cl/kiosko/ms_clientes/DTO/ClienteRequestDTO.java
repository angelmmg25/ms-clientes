package cl.kiosko.ms_clientes.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100,
            message = "El nombre no puede superar los 100 caracteres")
    private String nombre;

    @NotBlank(message = "El rut es obligatorio")
    @Size(max = 20,
            message = "El rut no puede superar los 20 caracteres")
    private String rut;

    @Email(message = "Debe ser un email válido")
    @NotBlank(message = "El email es obligatorio")
    @Size(max = 100,
            message = "El email no puede superar los 100 caracteres")
    private String email;
}
