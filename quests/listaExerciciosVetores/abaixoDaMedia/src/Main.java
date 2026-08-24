void main() {
    Scanner sc = new Scanner(System.in);
    double sum, avg;

    System.out.print("How many elements will the vector have? ");
    int n = sc.nextInt();
    double[] v = new double[n];

    for (int i = 0; i < v.length; i++) {
        System.out.print("Type a number: ");
        v[i] =  sc.nextDouble();
    }

    sum = 0;
    for (int j = 0; j < v.length; j++) {
        sum += v[j];
    }

    avg = sum / v.length;
    System.out.printf("Vector average: %.3f%n", avg);

    System.out.println("Below average elements");
    for (int k = 0; k < v.length; k++) {
        if (v[k] < avg)
            System.out.printf("%.1f%n", v[k]);
    }

    sc.close();
}