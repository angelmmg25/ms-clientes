package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.ClienteRequestDTO;
import cl.kiosko.ms_clientes.DTO.ClienteResponseDTO;
import cl.kiosko.ms_clientes.exception.ResourceNotFoundException;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteResponseDTO crear(ClienteRequestDTO dto) {

        if (repository.existsByRut(dto.getRut())) {
            throw new RuntimeException("El rut ya está registrado: " + dto.getRut());
        }

        if (repository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya está registrado: " + dto.getEmail());
        }

        Cliente cliente = Cliente.builder()
                .nombre(dto.getNombre())
                .rut(dto.getRut())
                .email(dto.getEmail())
                .build();

        Cliente guardado = repository.save(cliente);

        return convertirAResponseDTO(guardado);
    }

    public List<ClienteResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public ClienteResponseDTO obtener(Long id) {

        Cliente cliente = buscarEntidadPorId(id);

        return convertirAResponseDTO(cliente);
    }

    public ClienteResponseDTO actualizar(Long id, ClienteRequestDTO dto) {

        Cliente existente = buscarEntidadPorId(id);

        if (!existente.getRut().equals(dto.getRut())
                && repository.existsByRut(dto.getRut())) {

            throw new RuntimeException(
                    "El rut ya está registrado: " + dto.getRut());
        }

        if (!existente.getEmail().equals(dto.getEmail())
                && repository.existsByEmail(dto.getEmail())) {

            throw new RuntimeException(
                    "El email ya está registrado: " + dto.getEmail());
        }

        existente.setNombre(dto.getNombre());
        existente.setRut(dto.getRut());
        existente.setEmail(dto.getEmail());

        Cliente actualizado = repository.save(existente);

        return convertirAResponseDTO(actualizado);
    }

    public void eliminar(Long id) {

        Cliente cliente = buscarEntidadPorId(id);

        repository.delete(cliente);
    }

    private Cliente buscarEntidadPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado con ID: " + id));
    }

    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {

        return ClienteResponseDTO.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .rut(cliente.getRut())
                .email(cliente.getEmail())
                .build();
    }
}