void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter product data");
    System.out.print("Name: ");
    String name = sc.nextLine();

    System.out.print("Price: ");
    double price = sc.nextDouble();

    System.out.print("Quantity: ");
    int quantity = sc.nextInt();

    Product p = new Product(name, price, quantity);

    System.out.println("Name: " + p.name + ", Price: " + p.price + ", Quantity: " + p.quantity);

    sc.close();
}