package com.example;

import com.example.controller.MyController;
import com.example.repo.Repos;
import com.example.service.Services;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        var context = new AnnotationConfigApplicationContext(Config.class);
        MyController controller = context.getBean(MyController.class);
        Repos repos = context.getBean(Repos.class);
        Services services = context.getBean(Services.class);
        Repos repos1 = context.getBean(Repos.class);
        Services services1 = context.getBean(Services.class);



        System.out.println(controller);
        System.out.println(repos);
        System.out.println(services);
        System.out.println(repos1);
        System.out.println(services1);




        System.out.println(context.containsBean("tsstest"));


    }
}
