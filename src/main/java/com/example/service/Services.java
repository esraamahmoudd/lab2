package com.example.service;

import com.example.repo.Repos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
@Scope("singleton")
@Service
public class Services {

   @Autowired
   Repos   repos;


    private Services services;


    public Repos getRepos() {
        return repos;
    }
    //@Autowired
    public Services(Repos repos) {
        this.repos = repos;
    }


    @Autowired
    public void setServices(Repos repos) {
        this.repos = repos;
    }


}