void main() {
    Scanner sc = new Scanner(System.in);
    Rectangle r = new Rectangle();

    System.out.println("Enter rectangle width and height: ");
    r.Width = sc.nextDouble();
    r.Height = sc.nextDouble();

    System.out.println("Area = " + r.Area());
    System.out.println("Perimeter = " + r.Perimeter());
    System.out.println("Diagonal = " + r.Diagonal());

    sc.close();
}
