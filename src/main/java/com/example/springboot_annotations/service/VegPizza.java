package com.example.springboot_annotations.service;


public class VegPizza implements Pizza{

    @Override
    public String getPizza() {
        return "Veg Pizza!";
    }
}
