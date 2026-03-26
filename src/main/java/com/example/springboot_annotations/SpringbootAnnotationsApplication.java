package com.example.springboot_annotations;

import com.example.springboot_annotations.controller.MyController;
import com.example.springboot_annotations.controller.PizzaController;
import com.example.springboot_annotations.lazy.LazyLoader;
import com.example.springboot_annotations.propertysource.PropertySourceDemo;
import com.example.springboot_annotations.repository.MyRepository;
import com.example.springboot_annotations.scope.PrototypeBean;
import com.example.springboot_annotations.scope.SingletonBean;
import com.example.springboot_annotations.service.MyService;
import com.example.springboot_annotations.service.VegPizza;
import com.example.springboot_annotations.value.ValueAnnotationDemo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootAnnotationsApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(SpringbootAnnotationsApplication.class, args);

//        SingletonBean singletonBean1 = context.getBean(SingletonBean.class);
//        System.out.println(singletonBean1.hashCode());
//
//        SingletonBean singletonBean2 = context.getBean(SingletonBean.class);
//        System.out.println(singletonBean2.hashCode());
//
//        SingletonBean singletonBean3 = context.getBean(SingletonBean.class);
//        System.out.println(singletonBean3.hashCode());
//
//        PrototypeBean prototypeBean1 = context.getBean(PrototypeBean.class);
//        System.out.println(prototypeBean1.hashCode());
//
//        PrototypeBean prototypeBean2 = context.getBean(PrototypeBean.class);
//        System.out.println(prototypeBean2.hashCode());
//
//        PrototypeBean prototypeBean3 = context.getBean(PrototypeBean.class);
//        System.out.println(prototypeBean3.hashCode());
//
//        ValueAnnotationDemo valueAnnotationDemo = context.getBean(ValueAnnotationDemo.class);
//        System.out.println(valueAnnotationDemo.getDefaultName());
//        System.out.println(valueAnnotationDemo.getHost());
//        System.out.println(valueAnnotationDemo.getEmail());
//        System.out.println(valueAnnotationDemo.getPassword());
//        System.out.println(valueAnnotationDemo.getJavaHome());
//
//        PizzaController pizzaController = (PizzaController) context.getBean(
//                "pizzaController");
//        System.out.println(pizzaController.getPizza());

//        MyController myController = context.getBean(MyController.class);
//        System.out.println(myController.hello());
//
//        MyService myService = context.getBean(MyService.class);
//        System.out.println(myService.hello());
//
//        MyRepository myRepository = context.getBean(MyRepository.class);
//        System.out.println(myRepository.hello());
//
//        LazyLoader lazyLoader = context.getBean((LazyLoader.class));

//        VegPizza vegPizza = (VegPizza) context.getBean("vegPizza");
//        System.out.println(vegPizza.getPizza());

        PropertySourceDemo propertySourceDemo = context.getBean(PropertySourceDemo.class);
        System.out.println(propertySourceDemo.getHost());
        System.out.println(propertySourceDemo.getEmail());
        System.out.println(propertySourceDemo.getPassword());
        System.out.println(propertySourceDemo.getAppName());
        System.out.println(propertySourceDemo.getAppDesc());
	}

}
