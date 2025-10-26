package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class PersonRepository {

    Map<Integer,Person> personHashMap = new HashMap<>();

    public void addPerson(Person person){
        personHashMap.put(person.id(),person);
    }

    public Optional<Person> getPersonById(int id){
        Person personToReturn = personHashMap.get(id);
        return Optional.ofNullable(personToReturn);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PersonRepository that = (PersonRepository) o;
        return Objects.equals(personHashMap, that.personHashMap);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(personHashMap);
    }

    @Override
    public String toString() {
        return "PersonRepository{" +
                "personHashMap=" + personHashMap +
                '}';
    }
}
