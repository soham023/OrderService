package com.example.OrderService.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
/*  Annotation to mark a RestTemplate,RestClient.Builder or WebClient.Builder bean
  to  be configured to use a LoadBalancerClient */
//  Now RestTemplate/ RestClient will automatically pick up the value of Eureka which we have set up over here.
    @LoadBalanced
    RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
//   @Bean
//   @LoadBalanced
//   public RestTemplate restTemplate(){
//      return new RestTemplate();
//   }
}

// adding loadbalanced on a RestTemplate/RestClient enables client-side balancing.
// it intercept the local service names and resolve them into actual instances URL from Eureka
// This is what the basic  purpose of Eureka
// The concept of load balancing steps in when u have multiple instances of ProductService

// example
// You have a Eureka Client > with that Eureka Client You have registered PRODUCT_SERVICE
// and PRODUCT_SERVICE is running on multiple ports
// like PRODUCT_SERVICE > [10.0.0.12:8080, 10.0.0.13:8080, 10.0.0.14:8080, 10.0.0.15:8080]
// now using your restTemplate u are trying to hit product service
// restTemplate.getForObject("http://PRODUCT-SERVICE/api/products/1", Product.class)
// PRODUCT_SERVICE > Not a DNS Name ->
// that means if you put it into your browser it will not technically reach anywhere
// so @LoadBalanced comes into the picture
// @LoadBalanced  contacts Eureka to fetch the list of available instances of Product Service
// then @loadBalanced picks 1 of them and logically replaces with the actual URL.