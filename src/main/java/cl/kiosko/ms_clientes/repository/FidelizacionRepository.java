package cl.kiosko.ms_clientes.repository;

import cl.kiosko.ms_clientes.model.Fidelizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FidelizacionRepository extends JpaRepository<Fidelizacion, Long> {

    Optional<Fidelizacion> findByClienteId(Long clienteId);
}