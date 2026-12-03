package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.services.PersonServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/person")
public class PersonController {
    @Autowired
    private PersonServices services;

    @RequestMapping("/findById/{id}")
    public Person findById(@PathVariable("id") String id) {
        return services.findById(id);

    }

}
