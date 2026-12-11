public class Staff {
    String name;
    String dept;
    double salary;

    public Staff(String name, String dept, double salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getSalary() { return salary; }

    @Override
    public String toString() { return name + "($" + salary + ")"; }
}
