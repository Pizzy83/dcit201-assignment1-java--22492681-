public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
         new HourlyEmployee("Kofi Boateng", "H002", 20, 172),
                 new CommissionEmployee("Esi Owusu", "C003", 1500, 30000, 0.05),
        new Intern("Yaw Asante", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
    System.out.printf("Bonus (default 10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
     System.out.printf("Bonus (15%%): GHS %.2f%n%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
