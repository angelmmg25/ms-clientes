package cl.kiosko.ms_clientes.controller;

import cl.kiosko.ms_clientes.DTO.ClienteDTO;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    @PostMapping
    public Cliente crear(@Valid @RequestBody ClienteDTO dto) {
        return service.crear(dto);
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Long id,
                              @Valid @RequestBody ClienteDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Cliente eliminado";
    }
}