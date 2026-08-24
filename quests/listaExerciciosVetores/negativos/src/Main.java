void main() {
  Scanner sc = new Scanner(System.in);

  System.out.print("How many numbers you'll type? ");
  int n = sc.nextInt();
  int[] vect = new int[n];

  for (int i = 0; i < vect.length; i++) {
    System.out.print("Type a number: ");
    vect[i] = sc.nextInt();
  }

  System.out.println("Negative numbers:");
  for (int j = 0; j < vect.length; j++) {
    if (vect[j] < 0)
      System.out.println(vect[j]);
  }

  sc.close();
}