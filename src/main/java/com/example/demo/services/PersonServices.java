package com.example.demo.services;


import com.example.demo.model.Person;
import org.springframework.stereotype.Service;

@Service
public class PersonServices {

    public Person findById(String id){
        Person person = new Person();
        person.setId(1L);
        person.setFirstName("FirstName");
        person.setLastName("LastName");
        person.setAddress("address");
        return person;


    }

}
