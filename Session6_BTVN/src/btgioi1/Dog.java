package btgioi1;

public class Dog extends  Animal{
    private String color;

    public Dog() {
    }

    public Dog(String animalName, int age, String color) {
        super(animalName, age);
        this.color = color;
    }

    public void bark(){
        System.out.print("Woofff woffff!\n");
    }

}
