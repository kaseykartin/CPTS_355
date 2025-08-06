class Animal {
    protected String species;
    protected String name;

    public Animal(String species, String name) {
        this.species = species;
        this.name = name;
    }

    public void speak() {
        System.out.println("An animal makes a sound.");
    }

    public void displayDetails() {
        System.out.println("Species: " + species + ", Name: " + name);
    }
}

class Bird extends Animal {
    private double wingSpan;

    public Bird(String species, String name, double wingSpan) {
        super(species, name);
        this.wingSpan = wingSpan;
    }

    @Override
    public void speak() {
        System.out.println("Chirp Chirp!");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wing Span: " + wingSpan + " cm");
    }
}

class Mammal extends Animal {
    private String furColor;

    public Mammal(String species, String name, String furColor) {
        super(species, name);
        this.furColor = furColor;
    }

    @Override
    public void speak() {
        switch (species.toLowerCase()) {
            case "lion":
                System.out.println("Roar!");
                break;
            case "dog":
                System.out.println("Woof Woof!");
                break;
            case "cat":
                System.out.println("Meow!");
                break;
            default:
                System.out.println("A mammal makes a sound.");
        }
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fur Color: " + furColor);
    }
}

public class Main {
    public static void main(String[] args) {
        Bird parrot = new Bird("Parrot", "Polly", 25.5);
        parrot.displayDetails();
        parrot.speak();

        Mammal lion = new Mammal("Lion", "Leo", "Golden");
        lion.displayDetails();
        lion.speak();

        Mammal dog = new Mammal("Dog", "Buddy", "Brown");
        dog.displayDetails();
        dog.speak();

        Mammal cat = new Mammal("Cat", "Whiskers", "Black");
        cat.displayDetails();
        cat.speak();
    }
}