package cl.kiosko.ms_clientes.controller;

import cl.kiosko.ms_clientes.DTO.FidelizacionDTO;
import cl.kiosko.ms_clientes.model.Fidelizacion;
import cl.kiosko.ms_clientes.service.FidelizacionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fidelizacion")
public class FidelizacionController {

    private final FidelizacionService service;

    public FidelizacionController(FidelizacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Fidelizacion> listar() {
        return service.listar();
    }

    @PostMapping
    public Fidelizacion crear(@Valid @RequestBody FidelizacionDTO dto) {
        return service.crear(dto);
    }

    @PutMapping("/{id}")
    public Fidelizacion actualizar(@PathVariable Long id,
                                   @Valid @RequestBody FidelizacionDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Fidelización eliminada";
    }
}