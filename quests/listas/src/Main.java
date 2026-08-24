void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("How many employee will be entered: ");
    int n = sc.nextInt();

    List<Employee> list = new ArrayList<>();

    for (int i = 0; i < n; i++) {
        System.out.println();
        System.out.println("Employee #" + (i + 1));
        System.out.print("ID: ");
        Integer id = sc.nextInt();

        while (hasId(list, id)) {
            System.out.print("ID already taken, try again: ");
            id = sc.nextInt();
        }

        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Salary: ");
        Double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);
        list.add(emp);
    }

    System.out.println();
    System.out.println("Enter the employee id that will have salary increase: ");
    int idIncrease = sc.nextInt();

    Employee emp = list.stream().filter(x -> x.getId() == idIncrease).findFirst().orElse(null);

    //Integer pos = position(list, idIncrease);
    if (emp == null) {
        System.out.println("This id does not exist");
    }
    else {
        System.out.print("Enter the percentage: ");
        double percentage = sc.nextDouble();
        emp.salaryIncrease(percentage);
    }

    System.out.println();
    System.out.println("List of employees:");
    for (Employee x : list) {
        System.out.println(x);
    }

    sc.close();
}

public static Integer position (List<Employee> list, int id) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).getId() == id)
            return i;
    }
    return -1;
}

public static boolean hasId (List<Employee> list, int id) {
    Employee emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
    return emp != null;
}