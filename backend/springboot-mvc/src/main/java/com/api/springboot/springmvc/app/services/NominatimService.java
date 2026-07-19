package com.api.springboot.springmvc.app.services;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.Map;

@Service
public class NominatimService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${nominatim.url}")
    private String nominatimUrl;

    @Value("${nominatim.user-agent}")
    private String userAgent;

    public Map<String, Object> searchCoordinateByCity(String city) {

        String url = UriComponentsBuilder.fromUriString(nominatimUrl)
                .queryParam("city", city)
                .queryParam("format", "json")
                .queryParam("limit", 1)
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", userAgent);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        Map[] resultados = restTemplate.exchange(
                url,
                HttpMethod.GET,
                requestEntity,
                Map[].class
        ).getBody();

        Map<String, Object> ubicacion = new HashMap<>();

        if (resultados == null || resultados.length == 0) {
            ubicacion.put("mensaje", "No se encontraron coordenadas para la ciudad: " + city);
            return ubicacion;
        }

        Map<String, Object> primerResultado = resultados[0];
        ubicacion.put("latitud", primerResultado.get("lat"));
        ubicacion.put("longitud", primerResultado.get("lon"));
        return ubicacion;
    }
}
