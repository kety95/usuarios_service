package com.ketlyn.usuarios.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
class CepServiceTest {

    @InjectMocks
    private CepService cepService;

    @Mock
    private RestTemplate restTemplate;

    @Test
    void shouldReturnTrueForValidCep() {
        String cep = "01001000";
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("cep", "01001-000");

        when(restTemplate.getForObject(url, Map.class)).thenReturn(mockResponse);

        boolean isValid = cepService.validCep(cep);

        assertTrue(isValid);
    }

    @Test
    void shouldReturnFalseForInvalidCep() {
        String cep = "99999999";
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("erro", true);
        
        when(restTemplate.getForObject(url, Map.class)).thenReturn(mockResponse);

        boolean isValid = cepService.validCep(cep);

        assertFalse(isValid);
    }

    @Test
    void shouldReturnFalseWhenApiThrowsException() {
        String cep = "12345678";
        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        when(restTemplate.getForObject(url, Map.class)).thenThrow(new RestClientException("API indisponível"));

        boolean isValid = cepService.validCep(cep);

        assertFalse(isValid);
    }
}