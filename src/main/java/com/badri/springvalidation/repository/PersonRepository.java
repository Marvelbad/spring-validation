package com.badri.springvalidation.repository;

import com.badri.springvalidation.dto.Person;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class PersonRepository {

    private final List<Person> storage = new CopyOnWriteArrayList<>();

    public void save(Person person) {
        storage.add(person);
    }

    public List<Person> findAll() {
        return List.copyOf(storage);
    }
}