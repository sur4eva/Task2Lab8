package animals;

public abstract class Animal implements AnimalMove {
    protected String name;
    protected int age;
    protected double weight;

    public Animal() {}

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    public Animal(String name) {
        this.name = name;
    }

    public abstract void eat();
    public abstract void getVoice();

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{name='" + name + "', age=" + age + ", weight=" + weight + "}";
    }
}
