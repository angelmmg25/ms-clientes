package cl.kiosko.ms_clientes.repository;

import cl.kiosko.ms_clientes.model.Fidelizacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FidelizacionRepository extends JpaRepository<Fidelizacion, Long> {
}