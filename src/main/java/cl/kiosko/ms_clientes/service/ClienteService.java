package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.ClienteDTO;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public List<Cliente> listar() {
        return repo.findAll();
    }

    public Cliente crear(ClienteDTO dto) {

        Cliente cliente = Cliente.builder()
                .nombre(dto.getNombre())
                .rut(dto.getRut())
                .email(dto.getEmail())
                .build();

        return repo.save(cliente);
    }

    public Cliente actualizar(Long id, ClienteDTO dto) {

        Cliente existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        existente.setNombre(dto.getNombre());
        existente.setRut(dto.getRut());
        existente.setEmail(dto.getEmail());

        return repo.save(existente);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}