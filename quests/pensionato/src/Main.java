void main() {
    Scanner sc = new Scanner(System.in);
    Room[] r = new Room[10];

    System.out.print("How many rooms will be rented? ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        sc.nextLine();
        System.out.println("Guest #" + (i + 1));
        System.out.print("Name: ");
        String guest = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Room: ");
        int room = sc.nextInt();
        r[room] = new Room (guest, email);
    }

    System.out.println("Busy rooms:");
    for (int i = 0; i < r.length; i++) {
        if (r[i] != null)
            System.out.println(i + ": " + r[i]);
    }
    sc.close();
}