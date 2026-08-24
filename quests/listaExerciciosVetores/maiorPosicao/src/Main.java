void main() {
  Scanner sc = new Scanner(System.in);
  double highestNumber;
  int position;

  System.out.print("How many numbers you'll be type? ");
  int n = sc.nextInt();
  double[] numbers = new double[n];

  for (int i = 0; i < numbers.length; i++) {
    System.out.print("Type a number: ");
    numbers[i] = sc.nextInt();
  }

  highestNumber = numbers[0];
  position = 0;
  for (int k = 0; k < numbers.length; k++) {
    if (highestNumber < numbers[k]) {
      highestNumber = numbers[k];
      position = k;
    }
  }

  System.out.println("Highest number: " + highestNumber);
  System.out.println("Highest number position: " + position);

  sc.close();
}