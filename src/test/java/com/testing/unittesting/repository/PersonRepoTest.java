package com.testing.unittesting.repository;

import com.testing.unittesting.models.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class PersonRepoTest {

    @Autowired
    private PersonRepository personRepository;

    @Test
    void testExistsById() {
        Person person = new Person(null, "Test Name", "City");
        person = personRepository.save(person);

        boolean exists = personRepository.existsById(person.getPersonId());
        assertThat(exists).isTrue();
    }

    @Test
    void testFindByName() {
        Person person = new Person(null, "Test Name", "Nagpur");
        personRepository.save(person);

        Person result = personRepository.findByName("Test Name");

        assertThat(result).isNotNull();
        assertThat(result.getCity()).isEqualTo("Nagpur");
        assertThat(result.getName()).isEqualTo("Test Name");
    }
}
