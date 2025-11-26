package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Rex", 5, 20, "Brown", "Labrador"),
                new Pigeon("Sky", "Rock Pigeon"),
                new Blowfish("Spike", 1, 0.8, "Saltwater", 7.5)
        };

        AnimalBehavior[] behaviors = {
                (Dog) animals[0],
                (Pigeon) animals[1],
                (Blowfish) animals[2]
        };

        System.out.println("=== Sleep ===");
        for (AnimalBehavior b : behaviors)
            b.sleep();

        System.out.println("\n=== Move ===");
        for (Animal a : animals)
            a.move();

        System.out.println("\n=== Names ===");
        for (Animal a : animals)
            AnimalName.name(a.getName());

        System.out.println("\n=== Specific actions ===");
        ((Dog) animals[0]).fetch();
        ((Pigeon) animals[1]).fly();
        ((Blowfish) animals[2]).inflate();

        System.out.println("\n=== Full objects ===");
        for (Animal a : animals)
            System.out.println(a);
    }
}
