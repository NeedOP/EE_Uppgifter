package se.eli.demo;

import java.util.List;

public class Main {
    public static void main(String[] args) {


        List<String> names = List.of("Alice", "Bob", "Charlie");
        System.out.println("Names: " + names);

        // Enhanced switch
        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };
        System.out.println("Day: " + result);

        // Test
        PersonRecord person = new PersonRecord("Alice");
        System.out.println("Person's name: " + person.name());

        //  Test
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.makeSound();
        cat.makeSound();

        // Test
        IAnimal mammal = new IMammal() {};
        IAnimal reptile = new IReptile() {};

        AnimalUtil.describeAnimal(mammal);
        AnimalUtil.describeAnimal(reptile);
    }
}
