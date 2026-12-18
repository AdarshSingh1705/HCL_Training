

abstract class Car {
    protected String brand;
    protected String model;
    protected int year;

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public abstract void start();

    public void stop() {
        System.out.println("Car stopped.");
    }

    public abstract String getType();

    public String getDetails() {
        return getType() + " - " + brand + " " + model + " (" + year + ")";
    }

}

