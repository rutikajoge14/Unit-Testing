package com.testing.unittesting.service;

import com.testing.unittesting.models.Person;
import com.testing.unittesting.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;

    public List<Person> getAllPersons(){
        return personRepository.findAll();
    }
    public void DeleteById(Integer id){
        personRepository.deleteById(id);
    }
    public Person createPerson(Person person){
        Person newPerson = new Person();
        newPerson.setName(person.getName());
        newPerson.setCity(person.getCity());
        return personRepository.save(person);
    }
    public Person getPersonById(Integer id){
        return personRepository.findById(id).orElseThrow(()->
                new RuntimeException("Person not found"));
    }
}