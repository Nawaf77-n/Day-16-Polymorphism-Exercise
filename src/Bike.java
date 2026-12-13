public class Bike implements Vehicle {

    private String brand;
    private int hour;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    @Override
    public double calculateRetnal() {
        return getHour() * 10.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand: " + getBrand());
//        System.out.println("Rent hours: " + getHour());
        System.out.println("Hourly Rental Rate: $10.0");

    }
}
