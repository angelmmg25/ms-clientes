package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.FidelizacionDTO;
import cl.kiosko.ms_clientes.model.Fidelizacion;
import cl.kiosko.ms_clientes.model.Cliente;
import cl.kiosko.ms_clientes.repository.FidelizacionRepository;
import cl.kiosko.ms_clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FidelizacionService {

    private final FidelizacionRepository repo;
    private final ClienteRepository clienteRepo;

    public FidelizacionService(FidelizacionRepository repo, ClienteRepository clienteRepo) {
        this.repo = repo;
        this.clienteRepo = clienteRepo;
    }

    public List<Fidelizacion> listar() {
        return repo.findAll();
    }

    public Fidelizacion crear(FidelizacionDTO dto) {

        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Fidelizacion fidelizacion = Fidelizacion.builder()
                .puntosAcumulados(dto.getPuntosAcumulados())
                .cliente(cliente)
                .build();

        return repo.save(fidelizacion);
    }

    public Fidelizacion actualizar(Long id, FidelizacionDTO dto) {

        Fidelizacion existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Fidelización no encontrada"));

        existente.setPuntosAcumulados(dto.getPuntosAcumulados());

        return repo.save(existente);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}