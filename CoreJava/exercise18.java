class Animal {

    void makeSound() {

        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {

        System.out.println("Bark");
    }
}

public class Exercise18 {

    public static void main(String[] args) {

        Animal a = new Animal();
        Dog d = new Dog();

        a.makeSound();
        d.makeSound();
    }
}
for{
    void static void main(String(args[]));
    
}