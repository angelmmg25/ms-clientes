package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.AuditoriaEventDTO;
import cl.kiosko.ms_clientes.DTO.ClienteRequestDTO;
import cl.kiosko.ms_clientes.DTO.ClienteResponseDTO;
import cl.kiosko.ms_clientes.exception.DuplicateResourceException;
import cl.kiosko.ms_clientes.exception.ResourceNotFoundException;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final AuditoriaClientService auditoriaClientService;

    public ClienteService(
            ClienteRepository repository,
            AuditoriaClientService auditoriaClientService) {

        this.repository = repository;
        this.auditoriaClientService = auditoriaClientService;
    }

    public ClienteResponseDTO crear(ClienteRequestDTO dto) {

        if (repository.existsByRut(dto.getRut())) {
            throw new DuplicateResourceException(
                    "El rut ya está registrado: " + dto.getRut()
            );
        }

        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "El email ya está registrado: " + dto.getEmail()
            );
        }

        Cliente cliente = Cliente.builder()
                .nombre(dto.getNombre())
                .rut(dto.getRut())
                .email(dto.getEmail())
                .build();

        Cliente guardado = repository.save(cliente);

        auditoriaClientService.enviarAuditoria(
                AuditoriaEventDTO.builder()
                        .entidad("Cliente")
                        .accion("CREAR")
                        .usuario(dto.getEmail())
                        .estado("OK")
                        .detalle("Cliente creado correctamente")
                        .build()
        );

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
            throw new DuplicateResourceException(
                    "El rut ya está registrado: " + dto.getRut()
            );
        }

        if (!existente.getEmail().equals(dto.getEmail())
                && repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "El email ya está registrado: " + dto.getEmail()
            );
        }

        existente.setNombre(dto.getNombre());
        existente.setRut(dto.getRut());
        existente.setEmail(dto.getEmail());

        Cliente actualizado = repository.save(existente);

        auditoriaClientService.enviarAuditoria(
                AuditoriaEventDTO.builder()
                        .entidad("Cliente")
                        .accion("ACTUALIZAR")
                        .usuario(dto.getEmail())
                        .estado("OK")
                        .detalle("Cliente actualizado correctamente")
                        .build()
        );

        return convertirAResponseDTO(actualizado);
    }

    public void eliminar(Long id) {

        Cliente cliente = buscarEntidadPorId(id);

        repository.delete(cliente);

        auditoriaClientService.enviarAuditoria(
                AuditoriaEventDTO.builder()
                        .entidad("Cliente")
                        .accion("ELIMINAR")
                        .usuario(cliente.getEmail())
                        .estado("OK")
                        .detalle("Cliente eliminado correctamente")
                        .build()
        );
    }

    private Cliente buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado con ID: " + id
                        )
                );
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