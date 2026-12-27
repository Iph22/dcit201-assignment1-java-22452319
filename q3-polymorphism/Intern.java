// Name: David Iphy
// Student ID: 22452319
// Question 3

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        // every intern gets a fixed stipend of GHS 1200
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
