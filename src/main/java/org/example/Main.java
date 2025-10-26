package org.example;

import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //System.out.println(DaysOfWeek.MONDAY.getValue());

        DaysOfWeek test = DaysOfWeek.MONDAY;
    //System.out.println(test);
        System.out.println(test.getWeekdayOrWeekend(test));
        Person personone = new Person(3456,"Martin", DaysOfWeek.FRIDAY);
        Person persontwo = new Person(7856,"Martina", DaysOfWeek.TUESDAY);
        Person personthree = new Person(8546,"Munter",DaysOfWeek.SUNDAY);




        PersonRepository personRepository = new PersonRepository();




        personRepository.addPerson(personone);
        personRepository.addPerson(persontwo);
        personRepository.addPerson(personthree);

        Optional<Person> toTakeWithOptional = personRepository.getPersonById(3456);
        if(toTakeWithOptional.isPresent()){
            System.out.println(toTakeWithOptional.get().name());
            System.out.println(toTakeWithOptional.get().favoriteDay());
        }
        else{

            System.out.println("Optional war leer");
        }


    }
}