package animals;

public class Blowfish extends Fish implements AnimalBehavior {

    private double toxinLevel;

    public Blowfish() {}

    public Blowfish(String name, int age, double weight, String waterType, double toxinLevel) {
        super(name, age, weight, waterType);
        this.toxinLevel = toxinLevel;
    }


    public Blowfish(String name, double toxinLevel) {
        super(name);
        this.toxinLevel = toxinLevel;
    }

    @Override
    public void sleep() {
        System.out.println(name + " the blowfish sleeps.");
    }

    @Override
    public void move() {
        System.out.println(name + " swims.");
    }

    @Override
    public void eat() {
        System.out.println(name + " eats crustaceans.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " is silent.");
    }

    public void inflate() {
        System.out.println(name + " inflates!");
    }

    @Override
    public String toString() {
        return super.toString() + ", Blowfish{toxinLevel=" + toxinLevel + "}";
    }
}
