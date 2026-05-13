package cl.kiosko.ms_clientes.repository;

import cl.kiosko.ms_clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}