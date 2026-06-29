package cl.kiosko.ms_clientes.controller;

import cl.kiosko.ms_clientes.DTO.FidelizacionRequestDTO;
import cl.kiosko.ms_clientes.DTO.FidelizacionResponseDTO;
import cl.kiosko.ms_clientes.service.FidelizacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fidelizaciones")
@Tag(name = "Fidelizaciones", description = "Gestión de fidelización de clientes")
@SecurityRequirement(name = "bearerAuth")
public class FidelizacionController {

    private final FidelizacionService service;

    public FidelizacionController(FidelizacionService service) {
        this.service = service;
    }

    @Operation(summary = "Crear fidelización", description = "Registra una fidelización para un cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Fidelización creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "409", description = "El cliente ya tiene fidelización"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PostMapping
    public ResponseEntity<FidelizacionResponseDTO> crear(
            @Valid @RequestBody FidelizacionRequestDTO dto) {

        FidelizacionResponseDTO response = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar fidelizaciones", description = "Obtiene todas las fidelizaciones registradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fidelizaciones obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping
    public ResponseEntity<List<FidelizacionResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener fidelización por ID", description = "Obtiene una fidelización específica según su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fidelización encontrada"),
            @ApiResponse(responseCode = "404", description = "Fidelización no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<FidelizacionResponseDTO> obtener(
            @Parameter(description = "ID de la fidelización", example = "1")
            @PathVariable Long id) {

        return ResponseEntity.ok(service.obtener(id));
    }

    @Operation(summary = "Buscar fidelización por cliente", description = "Obtiene la fidelización asociada a un cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fidelización encontrada"),
            @ApiResponse(responseCode = "404", description = "Fidelización no encontrada para el cliente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<FidelizacionResponseDTO> buscarPorCliente(
            @Parameter(description = "ID del cliente", example = "1")
            @PathVariable Long clienteId) {

        return ResponseEntity.ok(service.buscarPorCliente(clienteId));
    }

    @Operation(summary = "Actualizar fidelización", description = "Actualiza los puntos acumulados de una fidelización")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fidelización actualizada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Fidelización no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<FidelizacionResponseDTO> actualizar(
            @Parameter(description = "ID de la fidelización", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody FidelizacionRequestDTO dto) {

        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar fidelización", description = "Elimina una fidelización según su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Fidelización eliminada correctamente"),
            @ApiResponse(responseCode = "404", description = "Fidelización no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID de la fidelización", example = "1")
            @PathVariable Long id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}