package se.eli.demo;


sealed interface Animal permits Dog, Cat {
    void makeSound();
}


final class Dog implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof woof!");
    }
}


final class Cat implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}


sealed interface IAnimal permits IMammal, IReptile { }


non-sealed interface IMammal extends IAnimal { }
non-sealed interface IReptile extends IAnimal { }


class AnimalUtil {
    public static void describeAnimal(IAnimal animal) {
        if (animal instanceof IMammal) {
            System.out.println("This animal is a mammal!");
        } else if (animal instanceof IReptile) {
            System.out.println("This animal is a reptile!");
        } else {
            System.out.println("Unknown animal type...");
        }
    }
}
