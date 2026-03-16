package com.example.backend;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.backend.repository.BeneficioRepository;
import com.example.ejb.Beneficio;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BeneficioTransferIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private BeneficioRepository beneficioRepository;

    @BeforeEach
    void setUp() {
        beneficioRepository.deleteAll();
    }

    @Test
    void transfereComSucesso() {
        Beneficio from = criarBeneficio("Origem", new BigDecimal("100.00"));
        Beneficio to = criarBeneficio("Destino", new BigDecimal("50.00"));

        Map<String, Object> payload = new HashMap<>();
        payload.put("fromId", from.getId());
        payload.put("toId", to.getId());
        payload.put("amount", 10.00);

        ResponseEntity<Void> transferResponse = restTemplate.postForEntity(
                "/api/v1/beneficios/transfer",
                new HttpEntity<>(payload),
                Void.class
        );

        assertThat(transferResponse.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        Beneficio fromAfter = restTemplate.getForEntity("/api/v1/beneficios/" + from.getId(), Beneficio.class).getBody();
        Beneficio toAfter = restTemplate.getForEntity("/api/v1/beneficios/" + to.getId(), Beneficio.class).getBody();

        assertThat(fromAfter).isNotNull();
        assertThat(toAfter).isNotNull();
        assertThat(fromAfter.getValor()).isEqualByComparingTo(new BigDecimal("90.00"));
        assertThat(toAfter.getValor()).isEqualByComparingTo(new BigDecimal("60.00"));
    }

    @Test
    void retorna422QuandoSaldoInsuficiente() {
        Beneficio from = criarBeneficio("Origem", new BigDecimal("5.00"));
        Beneficio to = criarBeneficio("Destino", new BigDecimal("0.00"));

        Map<String, Object> payload = new HashMap<>();
        payload.put("fromId", from.getId());
        payload.put("toId", to.getId());
        payload.put("amount", 10.00);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/v1/beneficios/transfer",
                new HttpEntity<>(payload),
                String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNPROCESSABLE_ENTITY);
        assertThat(response.getBody()).contains("\"message\":\"Saldo insuficiente\"");
    }

    private Beneficio criarBeneficio(String nome, BigDecimal valor) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("nome", nome);
        payload.put("descricao", "desc");
        payload.put("valor", valor);
        payload.put("ativo", true);

        ResponseEntity<Beneficio> response = restTemplate.postForEntity("/api/v1/beneficios", payload, Beneficio.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        return response.getBody();
    }
}
