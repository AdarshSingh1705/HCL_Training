import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Car> inventory = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            String type = sc.next();
            String brand = sc.next();
            String model = sc.next();
            int year = sc.nextInt();

            if (type.equalsIgnoreCase("Electric")) {
                inventory.add(new ElectricCar(brand, model, year));
            }
            else if (type.equalsIgnoreCase("Gas")) {
                inventory.add(new GasCar(brand, model, year));
            }
        }

        // Display Inventory
        for (Car car : inventory) {
            System.out.println(car.getDetails());
        }

        // Start All Cars
        for (Car car : inventory) {
            car.start();
        }

        sc.close();
    }

}
