package animals;

public class Pigeon extends Bird implements AnimalBehavior {

    private String species;

    public Pigeon() {}

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name);
        this.species = species;
    }

    @Override
    public void sleep() {
        System.out.println(name + " the pigeon sleeps.");
    }

    @Override
    public void move() {
        System.out.println(name + " flies.");
    }

    @Override
    public void eat() {
        System.out.println(name + " eats grains.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " says Coo!");
    }

    public void fly() {
        System.out.println(name + " is flying.");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String toString() {
        return super.toString() + ", Pigeon{species='" + species + "'}";
    }
}
