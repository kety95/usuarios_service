package com.ketlyn.usuarios.services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class CepService {
	@Autowired
	private RestTemplate restTemplate;
	
	public boolean validCep(String cep) {
		String url = "https://viacep.com.br/ws/" + cep + "/json/";
		try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            if (response != null && !response.containsKey("erro")){
            	return true;
            }else {
            	return false;
            }
        } catch (RestClientException e) {
            return false;
        }
	}
}
