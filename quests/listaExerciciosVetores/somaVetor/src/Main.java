void main() {
  Scanner sc = new Scanner(System.in);

  System.out.print("How many numbers you'll type? ");
  int n = sc.nextInt();
  sc.nextLine();
  double[] vect = new double[n];

  for (int i = 0; i < vect.length; i++) {
    System.out.print("Type a number: ");
    vect[i] = sc.nextDouble();
  }
  System.out.println("Valores: ");
  for (int j = 0; j < vect.length; j++) {
    System.out.println(vect[j]);
  }

  double sum = 0;
  for (int k = 0; k < vect.length; k++) {
    sum += vect[k];
  }

  System.out.printf("Sum = %.2f%n", sum);

  double avg = sum / n;

  System.out.printf("Average = %.2f%n", avg);

  sc.close();
}