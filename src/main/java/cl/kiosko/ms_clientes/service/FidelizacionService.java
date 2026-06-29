package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.FidelizacionRequestDTO;
import cl.kiosko.ms_clientes.DTO.FidelizacionResponseDTO;
import cl.kiosko.ms_clientes.exception.DuplicateResourceException;
import cl.kiosko.ms_clientes.exception.ResourceNotFoundException;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.model.Fidelizacion;
import cl.kiosko.ms_clientes.repository.ClienteRepository;
import cl.kiosko.ms_clientes.repository.FidelizacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FidelizacionService {

    private final FidelizacionRepository repository;
    private final ClienteRepository clienteRepository;

    public FidelizacionService(
            FidelizacionRepository repository,
            ClienteRepository clienteRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
    }

    public FidelizacionResponseDTO crear(FidelizacionRequestDTO dto) {

        Cliente cliente = buscarClientePorId(dto.getClienteId());

        if (repository.findByClienteId(dto.getClienteId()).isPresent()) {
            throw new DuplicateResourceException(
                    "El cliente ya tiene una fidelización registrada"
            );
        }

        Fidelizacion fidelizacion = Fidelizacion.builder()
                .puntosAcumulados(dto.getPuntosAcumulados())
                .cliente(cliente)
                .build();

        Fidelizacion guardada = repository.save(fidelizacion);

        return convertirAResponseDTO(guardada);
    }

    public List<FidelizacionResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public FidelizacionResponseDTO obtener(Long id) {
        Fidelizacion fidelizacion = buscarEntidadPorId(id);
        return convertirAResponseDTO(fidelizacion);
    }

    public FidelizacionResponseDTO buscarPorCliente(Long clienteId) {
        Fidelizacion fidelizacion = repository.findByClienteId(clienteId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fidelización no encontrada para el cliente con ID: " + clienteId
                        )
                );

        return convertirAResponseDTO(fidelizacion);
    }

    public FidelizacionResponseDTO actualizar(Long id, FidelizacionRequestDTO dto) {

        Fidelizacion existente = buscarEntidadPorId(id);

        existente.setPuntosAcumulados(dto.getPuntosAcumulados());

        Fidelizacion actualizada = repository.save(existente);

        return convertirAResponseDTO(actualizada);
    }

    public void eliminar(Long id) {
        Fidelizacion fidelizacion = buscarEntidadPorId(id);
        repository.delete(fidelizacion);
    }

    private Fidelizacion buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fidelización no encontrada con ID: " + id
                        )
                );
    }

    private Cliente buscarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado con ID: " + id
                        )
                );
    }

    private FidelizacionResponseDTO convertirAResponseDTO(Fidelizacion fidelizacion) {
        return FidelizacionResponseDTO.builder()
                .id(fidelizacion.getId())
                .puntosAcumulados(fidelizacion.getPuntosAcumulados())
                .clienteId(fidelizacion.getCliente().getId())
                .nombreCliente(fidelizacion.getCliente().getNombre())
                .build();
    }
}