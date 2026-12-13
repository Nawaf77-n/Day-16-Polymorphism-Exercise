public class Car implements Vehicle{

    private String model;
    private int days;

    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public double calculateRetnal() {
        return getDays() * 50.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + getModel());
//        System.out.println("Rent days: " + getDays());
        System.out.println("Daily Rental Rate: $50.0");

    }
}
