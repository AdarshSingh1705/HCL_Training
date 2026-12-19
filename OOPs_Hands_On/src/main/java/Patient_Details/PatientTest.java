package Patient_Details;

// Design a class Patient to track patient details:
// 1. Store name (String)
//2. Store weight & height (double)
//3. Constructor to initialize values
//4. Method BMI() to calculate BMI
//Formula: BMI = (weight in Pounds / (height × height)) × 703
//5. Create PatientTest class with main() to display BMI

public class PatientTest {
    public static void main(String[] args){

        Patient patient = new Patient("Adarsh", 75, 177);

        System.out.println("BMI of patient " + patient.getName() + " whose body weight is "+
                patient.getWeight() + " " + "and height is " + patient.getHeight() + " = " +  patient.BMI());

    }
}
