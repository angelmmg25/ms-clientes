package cl.kiosko.ms_clientes.controller;

import cl.kiosko.ms_clientes.DTO.FidelizacionRequestDTO;
import cl.kiosko.ms_clientes.DTO.FidelizacionResponseDTO;
import cl.kiosko.ms_clientes.service.FidelizacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fidelizaciones")
public class FidelizacionController {

    private final FidelizacionService service;

    public FidelizacionController(FidelizacionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FidelizacionResponseDTO> crear(
            @Valid @RequestBody FidelizacionRequestDTO dto) {

        FidelizacionResponseDTO response = service.crear(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<FidelizacionResponseDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FidelizacionResponseDTO> obtener(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.obtener(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FidelizacionResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody FidelizacionRequestDTO dto) {

        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}