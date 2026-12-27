// Name: David Iphy
// Student ID: 22452319
// Question 2

public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2345-23", 15, 3.00, "Madina - Circle"),
            new Taxi("GE-3456-22", 10.00, true),
            new Taxi("GN-4567-21", 10.00, false),
            new IntercityBus("AS-5678-24", 50, 40.00, "STC"),
            new VipBus("GW-6789-25", 30, 40.00, "VIP Jeoun", true)
        };

        double km = 20;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for " + km + " km: GHS " + String.format("%.2f", v.calculateFare(km)));
            System.out.println();
        }
    }
}
