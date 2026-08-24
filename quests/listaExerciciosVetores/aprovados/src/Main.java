void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("How many students will be entered? ");
    int n = sc.nextInt();
    Student[] s = new Student[n];

    for (int i = 0; i < s.length; i++) {
        sc.nextLine();
        System.out.println("Enter the name, n1 and n2 of " + (i + 1) + " student");
        String name = sc.nextLine();
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();

        s[i] = new Student(name, n1, n2);
    }

    System.out.println("Approved students:");
    for (int j = 0; j < s.length; j++) {
        double avg = (s[j].getN1() + s[j].getN2()) / 2;
        if (avg >= 6.0)
            System.out.println(s[j].getName());
    }

    sc.close();
}