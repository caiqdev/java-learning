void main() {
  Scanner sc = new Scanner(System.in);

  System.out.print("How many values will have each vector? ");
  int n = sc.nextInt();
  int[] a = new int[n];
  int[] b = new int[n];
  int[] c = new int[n];

  System.out.println("Enter the values for vector A:");
  for (int i = 0; i < a.length; i++) {
    a[i] = sc.nextInt();
  }

  System.out.println("Enter the values for vector B:");
  for (int j= 0; j < a.length; j++) {
    b[j] = sc.nextInt();
  }

  for (int k = 0; k < c.length; k++) {
    c[k] = a[k] + b[k];
  }

  System.out.println("Result vector (C):");
  for (int l = 0; l < c.length; l++) {
    System.out.println(c[l]);
  }

  sc.close();
}