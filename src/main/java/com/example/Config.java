package com.example;

import com.example.repo.Repos;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import java.time.format.TextStyle;

@Configuration
@ComponentScan(basePackages = "com.example",
//useDefaultFilters = false,
includeFilters = {
@ComponentScan.Filter(
//        type = FilterType.ANNOTATION,
//        classes = rep.class

//        type = FilterType.ASSIGNABLE_TYPE,
//        classes = Repos.class


        type = FilterType.REGEX,
        pattern = ".*\\.R.*"




)})
//excludeFilters = {
// @ComponentScan.Filter(
// type = FilterType.ANNOTATION,
//classes = rep.class)})
//
//

public class Config {
    @Bean
    public test tsstest() {
        return new test();


    }
}

