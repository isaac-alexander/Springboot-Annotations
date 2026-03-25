package com.example.springboot_annotations;

import com.example.springboot_annotations.controller.MyController;
import com.example.springboot_annotations.controller.PizzaController;
import com.example.springboot_annotations.lazy.LazyLoader;
import com.example.springboot_annotations.repository.MyRepository;
import com.example.springboot_annotations.service.MyService;
import com.example.springboot_annotations.service.VegPizza;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootAnnotationsApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(SpringbootAnnotationsApplication.class, args);
//        PizzaController pizzaController = (PizzaController) context.getBean(
//                "pizzaController");
//        System.out.println(pizzaController.getPizza());

        MyController myController = context.getBean(MyController.class);
        System.out.println(myController.hello());

        MyService myService = context.getBean(MyService.class);
        System.out.println(myService.hello());

        MyRepository myRepository = context.getBean(MyRepository.class);
        System.out.println(myRepository.hello());

        LazyLoader lazyLoader = context.getBean((LazyLoader.class));

//        VegPizza vegPizza = (VegPizza) context.getBean("vegPizza");
//        System.out.println(vegPizza.getPizza());
	}

}
