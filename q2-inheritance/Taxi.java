// Name: David Iphy
// Student ID: 22452319
// Question 2

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        // a taxi always has a capacity of 4
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // add 20%
        }
        return fare;
    }

    @Override
    public String getDetails() {
        if (airConditioned) {
            return super.getDetails() + " | A/C: Yes";
        } else {
            return super.getDetails() + " | A/C: No";
        }
    }
}
