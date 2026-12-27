// Name: David Iphy
// Student ID: 22452319
// Question 3

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4500),
            new HourlyEmployee("Kofi Boateng", "S002", 20, 170),
            new CommissionEmployee("Esi Owusu", "S003", 2000, 15000, 0.05),
            new Intern("Yaw Asante", "S004")
        };

        // each object uses its own getRole() and calculatePay()
        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("   " + Payroll.describe(e));
        }

        System.out.println();
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        Employee first = staff[0];
        System.out.println("Bonus for " + first.getName() + " (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(first)));
        System.out.println("Bonus for " + first.getName() + " (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(first, 15)));
    }
}
