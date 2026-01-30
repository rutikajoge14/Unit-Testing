package com.testing.unittesting.service;

import com.testing.unittesting.models.Person;
import com.testing.unittesting.repository.PersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonService personService;

    @Test
    void getAllPerson(){
        Person person1 = new Person(null,"Radhika","Nagpur");
        Person person2 = new Person(null,"Priya","Delhi");
        given(personRepository.findAll()).willReturn(List.of(person1,person2));
        List<Person> personList = personService.getAllPersons();
        assertThat(personList).isNotNull();
        assertThat(personList.size()).isEqualTo(2);
        verify(personRepository).findAll();
    }
    //Create person
    @Test
    void deleteById(){
        willDoNothing().given(personRepository).deleteById(1);
        personService.DeleteById(1);
        verify(personRepository).deleteById(1);
    }
    @Test
    void shouldSavePerson(){
        Person input = new Person(null,"Rutika","Nagpur");
        Person saved = new Person(10,"Vishranti","Mumbai");
        given(personRepository.save(input)).willReturn(saved);
        Person result = personService.createPerson(input);
        assertThat(result.getPersonId()).isEqualTo(10);
        verify(personRepository).save(input);
    }
    @Test
    void getPersonByIdSuccess(){
        Person p = new Person(1,"Akriti","Nagpur");
        given(personRepository.findById(1)).willReturn(Optional.of(p));
        Person result = personService.getPersonById(1);
        assertThat(result.getName()).isEqualTo("Akriti");
        verify(personRepository).findById(1);
    }
    //get person by id test case failed
    @Test
    void getPersonByIdFailed(){
        given(personRepository.findById(1))
                .willReturn(Optional.empty());
        assertThatThrownBy(()-> personService.getPersonById(1))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Person not found");
    }
}


