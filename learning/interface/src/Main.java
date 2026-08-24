void main() {
    Scanner sc = new Scanner(System.in);

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    System.out.println("Enter rental data:");
    System.out.print("Car model: ");
    String carModel = sc.nextLine();

    System.out.print("Start rental data (dd/MM/yyyy hh:mm): ");
    LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);

    System.out.print("Finish rental data (dd/MM/yyyy hh:mm): ");
    LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);

    carRental cr = new carRental(start, finish, new Vehicle(carModel));

    System.out.print("Enter price per hour: ");
    double pricePerHour = sc.nextDouble();

    System.out.print("Enter price per day: ");
    double pricePerDay = sc.nextDouble();

    RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());

    rentalService.processInvoice(cr);

    System.out.println("Invoice");
    System.out.println("Basic payment: " + cr.getInvoice().getBasicPayment());
    System.out.println("Tax: " + cr.getInvoice().getTax());
    System.out.println("Total payment: " + cr.getInvoice().getTotalPayment());

    sc.close();
}