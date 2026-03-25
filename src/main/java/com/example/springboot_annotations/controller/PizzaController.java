package com.example.springboot_annotations.controller;

import com.example.springboot_annotations.service.Pizza;
import com.example.springboot_annotations.service.VegPizza;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

public class PizzaController {

    private Pizza pizza;

    // @Autowired
    public PizzaController(Pizza pizza) {
        this.pizza = pizza;
    }


//    @Autowired
//    public void setVegPizza(VegPizza vegPizza) {
//        this.vegPizza = vegPizza;
//    }

    public String getPizza() {
        return pizza.getPizza();
    }

    public void init() {
        System.out.println("Initialization Logic");
    }

    public void destroy() {
        System.out.println("Destruction Logic");
    }
}
