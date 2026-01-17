package com.example.personaadhaar.service;


import java.util.List;
import com.example.personaadhaar.entity.Person;

public interface PersonService {

    Person savePerson(Person person);
    Person getPersonById(Long id);
    List<Person> getAllPersons();
    Person updatePerson(Long id, Person person);
    void deletePerson(Long id);
}

