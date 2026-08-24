void main() {
    Scanner sc = new Scanner(System.in);
    List<Person> list = new ArrayList<>();

    System.out.print("Enter the number of tax payers: ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.println();
        System.out.println("Tax payer #" + (i + 1) + " data:");

        System.out.print("Natural or legal (n/l)? ");
        char ch = sc.next().charAt(0);

        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Yearly income: ");
        Double yearlyIncome = sc.nextDouble();

        if (ch == 'n') {
            System.out.print("Health expenses: ");
            Double healthExpenses = sc.nextDouble();

            list.add(new NaturalPerson(name, yearlyIncome, healthExpenses));
        } else {
            System.out.print("Quantity of employees: ");
            Integer quantityEmployees = sc.nextInt();

            list.add(new LegalPerson(name, yearlyIncome, quantityEmployees));
        }
    }

    System.out.println();
    System.out.println("Taxes paid:");

    double totalTaxes = 0.0;
    for (Person p : list) {
        System.out.println(p.getName() + ": $ " + String.format("%.2f", p.paymentTax()));
        totalTaxes += p.paymentTax();
    }

    System.out.println();
    System.out.printf("Total taxes: $ %.2f", totalTaxes);

    sc.close();
}