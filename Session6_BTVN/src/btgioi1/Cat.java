package btgioi1;

public class Cat extends Animal{
    private String breed;

    public Cat() {
    }

    public Cat(String animalName, int age, String breed) {
        super(animalName, age);
        this.breed = breed;
    }
    public void meow(){
        System.out.print("Mewoooo!\n");
    }

}
