public class Employee {
    String name;
    double grossSalary;
    double tax;

    public double NetSalary() {
        return grossSalary - tax;
    }

    public void IncreaseSalary(double percentage) {
        System.out.println("Updated data: " + name + ", $ " + (NetSalary() + grossSalary * (percentage/100)));
    }
}
