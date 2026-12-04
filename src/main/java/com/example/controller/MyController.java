package com.example.controller;

import com.example.repo.Repos;
import com.example.service.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class MyController {

    @Autowired
    private  Services services;


    //@Autowired
    public MyController(Services services) {
        this.services = services;
        System.out.println("con1");
    }
    public MyController() {
        this.services = new Services(null);
        System.out.println("con2");
    }
//    @Autowired
    public MyController(Services services, Repos repos) {
        this.services = services;
        System.out.println("con3");
    }


}