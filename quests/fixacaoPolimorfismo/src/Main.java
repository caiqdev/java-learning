void main() throws ParseException{
    Scanner sc = new Scanner(System.in);
    List<Product> list = new ArrayList<>();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    System.out.print("Enter the number of products: ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.println();
        System.out.println("Product #" + (i + 1) + " data: ");
        System.out.print("Common, used or imported (c/u/i) product? ");
        char ch = sc.next().charAt(0);

        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        if (ch == 'c') {
            list.add(new Product(name, price));
        } else if (ch == 'u') {
            System.out.print("Manufacture date (DD/MM/YYYY): ");
            Date manufactureDate = sdf.parse(sc.next());

            list.add(new UsedProduct(name, price, manufactureDate));
        } else {
            System.out.print("Custom fee: ");
            double customFee = sc.nextDouble();

            list.add(new ImportedProduct(name, price, customFee));
        }
    }

    System.out.println();
    System.out.println("Price tags:");
    for (Product p : list) {
        System.out.println(p.priceTag());
    }

    sc.close();
}