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
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.backend.repository.BeneficioRepository;
import com.example.ejb.Beneficio;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BeneficioCrudIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private BeneficioRepository beneficioRepository;

    @BeforeEach
    void setUp() {
        beneficioRepository.deleteAll();
    }

    @Test
    void crudCompleto() {
        Beneficio created = criarBeneficio("Beneficio X", new BigDecimal("10.00"));
        assertThat(created.getId()).isNotNull();

        ResponseEntity<Beneficio[]> listResponse = restTemplate.getForEntity("/api/v1/beneficios", Beneficio[].class);
        assertThat(listResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listResponse.getBody()).isNotNull();
        assertThat(listResponse.getBody().length).isEqualTo(1);
        assertThat(listResponse.getBody()[0].getNome()).isEqualTo("Beneficio X");

        Map<String, Object> updatePayload = new HashMap<>();
        updatePayload.put("nome", "Beneficio Y");
        updatePayload.put("descricao", "desc");
        updatePayload.put("valor", 25.50);
        updatePayload.put("ativo", true);

        ResponseEntity<Beneficio> updateResponse = restTemplate.exchange(
                "/api/v1/beneficios/" + created.getId(),
                HttpMethod.PUT,
                new HttpEntity<>(updatePayload),
                Beneficio.class
        );

        assertThat(updateResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(updateResponse.getBody()).isNotNull();
        assertThat(updateResponse.getBody().getNome()).isEqualTo("Beneficio Y");
        assertThat(updateResponse.getBody().getValor()).isEqualByComparingTo(new BigDecimal("25.50"));

        ResponseEntity<Void> deleteResponse = restTemplate.exchange(
                "/api/v1/beneficios/" + created.getId(),
                HttpMethod.DELETE,
                HttpEntity.EMPTY,
                Void.class
        );
        assertThat(deleteResponse.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        ResponseEntity<String> getDeleted = restTemplate.getForEntity("/api/v1/beneficios/" + created.getId(), String.class);
        assertThat(getDeleted.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(getDeleted.getBody()).contains("\"message\":\"Benefício não encontrado\"");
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
