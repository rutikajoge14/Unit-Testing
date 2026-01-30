package com.testing.unittesting.repository;

import com.testing.unittesting.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person,Integer> {

    @Override
    boolean existsById(Integer integer);

    Person findByName(String name);
}
