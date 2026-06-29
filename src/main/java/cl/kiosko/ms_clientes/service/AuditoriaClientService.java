package cl.kiosko.ms_clientes.service;

import cl.kiosko.ms_clientes.DTO.AuditoriaEventDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AuditoriaClientService {

    private static final Logger log =
            LoggerFactory.getLogger(AuditoriaClientService.class);

    private final WebClient webClient;

    @Value("${auditoria.service.token}")
    private String token;

    public AuditoriaClientService(WebClient auditoriaWebClient) {
        this.webClient = auditoriaWebClient;
    }

    public void enviarAuditoria(AuditoriaEventDTO dto) {

        log.info(
                "Enviando evento de auditoría: entidad={}, acción={}, usuario={}",
                dto.getEntidad(),
                dto.getAccion(),
                dto.getUsuario()
        );

        webClient.post()
                .uri("/api/v1/auditorias/evento")
                .header("Authorization", "Bearer " + token)
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(Void.class)
                .doOnSuccess(response ->
                        log.info("Evento enviado correctamente al microservicio de auditoría"))
                .doOnError(error ->
                        log.error("Error enviando auditoría: {}", error.getMessage()))
                .retry(2)
                .subscribe();
    }
}