package animals;

public class Fish extends Animal {
    protected String waterType;

    public Fish() {}

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }


    public Fish(String name) {
        super(name);
        this.waterType = "Unknown"; // значение по умолчанию
    }

    @Override
    public void eat() {
        System.out.println(name + " eats algae.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " stays silent.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Fish{waterType='" + waterType + "'}";
    }
}
