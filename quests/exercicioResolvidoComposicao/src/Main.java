void main() throws ParseException {
    Scanner sc = new Scanner(System.in);
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


    System.out.print("Enter department's name: ");
    String departmentName = sc.nextLine();

    System.out.println("Enter Worker data: ");
    System.out.print("Name: ");
    String name = sc.nextLine();

    System.out.print("Level: ");
    String workerLevel = sc.nextLine();

    System.out.print("Base salary: ");
    double baseSalary = sc.nextDouble();

    Worker worker = new Worker(name, WorkerLevel.valueOf(workerLevel), baseSalary, new Department(departmentName));

    System.out.println("How many contracts to this worker? ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.println();
        System.out.println("Enter contract #" + (i + 1) + " data");

        System.out.print("Date (DD/MM/YYYY): ");
        Date contractDate = sdf.parse(sc.next());

        System.out.print("Value per hour: ");
        double valuePerHour = sc.nextDouble();

        System.out.print("Duration (hours): ");
        int hours = sc.nextInt();

        HourContract contract = new HourContract(contractDate, hours, valuePerHour);
        worker.addContract(contract);
    }

    System.out.println();
    System.out.print("Enter month and year to calculate income (MM/YYYY): ");
    String monthAndYear = sc.next();

    int month = Integer.parseInt(monthAndYear.substring(0, 2));
    int year = Integer.parseInt(monthAndYear.substring(3));

    System.out.println("Name: " + worker.getName());
    System.out.println("Department: " + worker.getDepartment().getName());
    System.out.println("Income for " + monthAndYear + ": " + String.format("%.2f", worker.income(year, month)));

    sc.close();
}