package cl.kiosko.ms_clientes.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${auditoria.service.url}")
    private String auditoriaServiceUrl;

    @Bean
    public WebClient auditoriaWebClient() {

        return WebClient.builder()
                .baseUrl(auditoriaServiceUrl)
                .build();
    }
}