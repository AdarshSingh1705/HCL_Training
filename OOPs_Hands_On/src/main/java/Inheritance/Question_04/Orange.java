package Inheritance.Question_04;

public class Orange extends Fruit{

    private Fruit fruit;

    public Orange(String size){
        super("Orange", "Sweet & citrus", size);
    }

    @Override
    public void eat() {
        System.out.println("The " + name + " tastes " + taste + ".");
    }
}
