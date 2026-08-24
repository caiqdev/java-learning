void main() throws ParseException {
    Scanner sc = new Scanner(System.in);
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    System.out.println("Enter client data:");
    System.out.print("Name: ");
    String name = sc.nextLine();

    System.out.print("Email: ");
    String email = sc.nextLine();

    System.out.print("Birth date (DD/MM/YYYY): ");
    Date birthDate = sdf.parse(sc.next());

    Client client = new Client(name, email, birthDate);

    System.out.println();
    System.out.println("Enter order data:");
    System.out.print("Status: ");
    OrderStatus status = OrderStatus.valueOf(sc.next());

    Order order = new Order(new Date(), client, status);

    System.out.print("How many items to this order? ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.println();
        System.out.println("Enter #" + (i + 1) + " item data:");

        sc.nextLine();
        System.out.print("Product name: ");
        String productName = sc.nextLine();

        System.out.print("Product price: ");
        Double productPrice = sc.nextDouble();

        Product product = new Product(productName, productPrice);

        System.out.print("Quantity");
        Integer quantity = sc.nextInt();

        OrderItem orderItem = new OrderItem(quantity, productPrice, product);

        order.addItem(orderItem);
    }

    System.out.println( );
    System.out.println("ORDER SUMMARY:");
    System.out.println(order);

    sc.close();
}