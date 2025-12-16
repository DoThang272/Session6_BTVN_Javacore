package btgioi1;

public class Animal {
    private String animalName ;
    private int age;

    public Animal() {
    }

    public Animal(String animalName, int age) {
        this.animalName = animalName;
        this.age = age;
    }

    public String getAnimalName() {
        return animalName;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void makeSound(){
        System.out.printf("DOng vat %s, %d tuoi co tieng keu: ", this.animalName, this.age);
    }

    public static void main(String[] args) {
        Dog dog = new Dog("Lucky", 3, "Brown");
        dog.makeSound();
        dog.bark();

        Cat cat = new Cat("Kitty", 2, "Persian");
        cat.makeSound();
        cat.meow();
    }

}
