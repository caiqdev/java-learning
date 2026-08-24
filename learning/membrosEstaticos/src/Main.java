void main () {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter radius: ");
    double radius = sc.nextDouble();

    double c = Calculadora.cincumference(radius);

    double v = Calculadora.volumn(radius);

    System.out.printf("Circumference: %.2f%n", c);
    System.out.printf("Volumn: %.2f%n", v);
    System.out.printf("PI value: %.2f%n", Calculadora.PI);

    sc.close();
}