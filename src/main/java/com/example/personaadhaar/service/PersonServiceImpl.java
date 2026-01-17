package com.example.personaadhaar.service;


import java.util.List;
import org.springframework.stereotype.Service;
import com.example.personaadhaar.entity.Person;
import com.example.personaadhaar.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public Person savePerson(Person person) {
        return personRepository.save(person);
    }

    @Override
    public Person getPersonById(Long id) {
        return personRepository.findById(id).orElse(null);
    }

    @Override
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @Override
    public Person updatePerson(Long id, Person person) {
        Person existing = personRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(person.getName());
            existing.setAge(person.getAge());
            existing.setAadhaar(person.getAadhaar());
            return personRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}

