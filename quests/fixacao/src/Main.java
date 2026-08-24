void main() {
    Scanner sc = new Scanner(System.in);
    Account a;

    System.out.print("Enter account number: ");
    int number = sc.nextInt();

    System.out.print("Enter account holder: ");
    sc.nextLine();
    String name = sc.nextLine();

    System.out.print("You want do a initial deposit (y/n)? ");
    char decision = sc.next().charAt(0);

    if (decision == 'y') {
        System.out.print("Enter initial deposit value: ");
        double balance = sc.nextDouble();
        a = new Account(number, name, balance);
    } else {
        a = new Account(number, name);
    }

    System.out.println("Account data");
    a.accountData();

    System.out.print("Enter a deposit value: ");
    double value = sc.nextDouble();
    System.out.println("Updated account data");
    a.deposit(value);

    System.out.print("Enter a withdraw value: ");
    value = sc.nextDouble();
    System.out.println("Updated account data");
    a.withdraw(value);

    sc.close();
}