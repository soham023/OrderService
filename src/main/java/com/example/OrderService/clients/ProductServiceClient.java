package com.example.OrderService.clients;

import com.example.OrderService.dto.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {
//    private final RestTemplateBuilder restTemplateBuilder;

    private final RestClient restClient;
    public ProductServiceClient(RestClient.Builder builder) {
        this.restClient = builder
//                .baseUrl("http://localhost:3000")
                .baseUrl("https://ECOM")
                .build();

    }

//    public ProductServiceClient(RestTemplateBuilder restTemplateBuilder){
//        this.restTemplateBuilder = restTemplateBuilder;
//    }

    public ProductDTO getProductById(Long productId){
//        RestTemplate restTemplate = restTemplateBuilder.build();
//
//        String url = "http://localhost:3000/api/products/" + productId;
//        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url, ProductDTO.class);
//        return response.getBody();
        return restClient.get()
                // not the best way to expose the url
                .uri("/api/products/productById/{productId}", productId)
                .retrieve()
                .body(new ParameterizedTypeReference<ProductDTO>() {
                });
    }
}
