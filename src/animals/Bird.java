package animals;

public class Bird extends Animal {
    protected String featherColor;

    public Bird() {}

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    // 🔹 Новый конструктор с одним параметром name
    public Bird(String name) {
        super(name);
        this.featherColor = "Unknown"; // можно задать цвет по умолчанию
    }

    @Override
    public void eat() {
        System.out.println(name + " pecks seeds.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " chirps.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Bird{featherColor='" + featherColor + "'}";
    }
}
