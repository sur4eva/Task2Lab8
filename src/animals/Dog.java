package animals;

public class Dog extends Mammal implements AnimalBehavior {

    private String breed;

    public Dog() {}

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed; // гг
    }
    public void die() {
        System.out.println(name + " is dead!");
    }


    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    @Override
    public void sleep() {
        System.out.println(name + " the dog sleeps.");
    }

    @Override
    public void move() {
        System.out.println(name + " runs.");
    }

    @Override
    public void eat() {
        System.out.println(name + " eats dog food.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " says Woof!");
    }

    public void fetch() {
        System.out.println(name + " fetches a stick.");
    }

    // 🔹 Новый метод для коммита
    public void play() {
        System.out.println(name + " is playing with a ball!");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return super.toString() + ", Dog{breed='" + breed + "'}";
    }
}

