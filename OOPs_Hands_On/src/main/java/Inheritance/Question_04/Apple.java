package Inheritance.Question_04;

public class Apple extends Fruit{

    public Apple(String size){
        super("Apple", "Sweet & crisp", size);
    }

    @Override
    public void eat() {
        System.out.println("The " + name + " tastes " + taste + ".");
    }

}
