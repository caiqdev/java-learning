void main() {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    double[] vect = new double[n];

    for (int i = 0; i < n; i++) {
        vect[i] = sc.nextDouble();
    }

    double sum = 0;
    for (int i = 0; i < n; i++) {
        sum += vect[i];
    }

    double average = sum / n;
    System.out.printf("Average height: %.2f%n", average);

    sc.close();
}