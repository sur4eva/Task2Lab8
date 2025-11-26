package animals;

public class Mammal extends Animal {
    protected String furColor;

    public Mammal() {}

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }


    public Mammal(String name) {
        super(name);
        this.furColor = "Unknown"; // цвет по умолчанию
    }

    @Override
    public void eat() {
        System.out.println(name + " the mammal eats.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " makes a mammal sound.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Mammal{furColor='" + furColor + "'}";
    }
}
