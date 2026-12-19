package Patient_Details;

public class Patient {
    private String name;
    private double weight;
    private double height;

    public Patient(String name, double weight, double height){
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    public String getName(){
         return  name;
    }
    public double getWeight(){
        return weight;
    }

    public double getHeight(){
        return height;
    }

    public double BMI(){
        return ((weight * 2.204623)/ (height*height)) * 703;
    }

}
