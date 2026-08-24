void main() {
    Scanner sc = new Scanner(System.in);

    try {
        System.out.println("Enter account data:");
        System.out.print("Number: ");
        Integer number = sc.nextInt();

        sc.nextLine();
        System.out.print("Holder: ");
        String holder = sc.nextLine();

        System.out.print("Initial balance: ");
        Double balance = sc.nextDouble();

        System.out.print("Withdraw limit: ");
        Double withdrawLimit = sc.nextDouble();

        Account acc = new Account(number, holder, balance, withdrawLimit);

        System.out.println();
        System.out.print("Enter amount for withdraw: ");
        Double amount = sc.nextDouble();
        acc.withdraw(amount);
    }
    catch (BusinessException e) {
        System.out.println("Withdraw error: " + e.getMessage());
    }

    sc.close();
}