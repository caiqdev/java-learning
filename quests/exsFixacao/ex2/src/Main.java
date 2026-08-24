void main() {
    Scanner sc = new Scanner(System.in);
    Employee e = new Employee();

    System.out.println("Enter the employee data");
    System.out.print("Name: ");
    e.name = sc.nextLine();

    System.out.print("Gross salary: ");
    e.grossSalary = sc.nextDouble();

    System.out.print("Tax: ");
    e.tax = sc.nextDouble();

    System.out.println("Employee: " + e.name + ", $ " + e.NetSalary());

    System.out.print("Which percentage to increase salary: ");
    double percentage = sc.nextDouble();

    e.IncreaseSalary(percentage);

    sc.close();
}