public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if(airConditioned){
           return fare = fare * 1.20;
        }else{
            return fare;
        }
    }

    @Override
    public String getDetails() {
        if(airConditioned){
            return super.getDetails() + " | A/C: " +   "Yes" ;
        }else{
            return super.getDetails() + " | A/C: " +   "No";
        }
        
    }
//     @Override
// public String getRegistrationNumber() {
//     return "TAXI";
// }
}
