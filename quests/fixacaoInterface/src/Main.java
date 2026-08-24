void main() throws  ParseException{
    Scanner sc = new Scanner(System.in);
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    System.out.println("Enter contract data:");
    System.out.print("Number: ");
    int number = sc.nextInt();

    System.out.print("Date (dd/MM/yyyy): ");
    LocalDate date = LocalDate.parse(sc.next(), dtf);

    System.out.print("Contract value: ");
    double totalValue = sc.nextDouble();

    Contract contract = new Contract(number, date, totalValue);

    System.out.print("Enter the number of installments: ");
    int months = sc.nextInt();

    ContractService service = new ContractService(new PaypalService());

    service.processContract(contract, months);

    System.out.println("Installments");
    for (Installment installment : contract.getInstalments()) {
        System.out.println(installment);
    }

    sc.close();
}