void main() {
    Scanner sc = new Scanner(System.in);
    Student s = new Student();

    System.out.print("Student name: ");
    s.name = sc.nextLine();

    System.out.print("First quarter note: ");
    s.n1 = sc.nextDouble();

    System.out.print("Second quarter note: ");
    s.n2 = sc.nextDouble();

    System.out.print("Third quarter note: ");
    s.n3 = sc.nextDouble();

    System.out.println("Final note: " + s.FinalNote());

    if (s.FinalNote() > 60.0) {
        System.out.println("Pass");
    }
    else {
        System.out.println("Failed");
        System.out.println("Missing " + s.MissingPoints() + " points");
    }

    sc.close();
}