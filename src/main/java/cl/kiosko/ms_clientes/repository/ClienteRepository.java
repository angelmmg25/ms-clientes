package cl.kiosko.ms_clientes.repository;

import cl.kiosko.ms_clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByRut(String rut);

    Optional<Cliente> findByEmail(String email);

    boolean existsByRut(String rut);

    boolean existsByEmail(String email);
}