package com.example.springboot_annotations.config;

import com.example.springboot_annotations.controller.PizzaController;
import com.example.springboot_annotations.service.NonVegPizza;
import com.example.springboot_annotations.service.Pizza;
import com.example.springboot_annotations.service.VegPizza;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration

public class AppConfig {

    @Bean
    @Lazy
    public Pizza vegPizza() {
        return new VegPizza();
    }

    @Bean
    public Pizza nonVegPizza() {
        return new NonVegPizza();
    }

    @Bean(initMethod = "init", destroyMethod = "destroy")
    public PizzaController pizzaController() {
        return new PizzaController(nonVegPizza());
    }
}
