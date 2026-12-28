public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 5.00, true),
            new IntercityBus("AS-9012-22", 45, 20.00, "STC"),
            new VipBus("GW-3456-24", 33, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}
