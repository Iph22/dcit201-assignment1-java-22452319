// Name: David Iphy
// Student ID: 22452319
// Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total = total + e.calculatePay();
        }
        return total;
    }

    // bonus of 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a whole percentage, for example 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
