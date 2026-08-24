void main() {
    Scanner sc = new Scanner(System.in);
    double highestHeight, lowestHeight, sumHeightF, avg;
    int quantityF, quantityM;

    System.out.print("How many persons will'be entered? ");
    int n = sc.nextInt();
    Person[] p = new Person[n];


    quantityF = 0;
    quantityM = 0;
    sumHeightF = 0;
    for (int i = 0; i < p.length; i++) {
        System.out.print("Height: ");
        double h = sc.nextDouble();
        System.out.print("Gender: ");
        char g = sc.next().charAt(0);
        System.out.println();

        if (g == 'F') {
            quantityF++;
            sumHeightF += h;
        }
        else
            quantityM++;

        p[i] = new Person(h, g);
    }

    highestHeight = p[0].getHeight();
    lowestHeight = p[0].getHeight();
    for (int j = 1; j < p.length; j++) {
        if (highestHeight < p[j].getHeight())
            highestHeight = p[j].getHeight();

        if (lowestHeight > p[j].getHeight())
            lowestHeight = p[j].getHeight();
    }

    System.out.printf("Lowest height: %.2f%n", lowestHeight);
    System.out.printf("Highest height: %.2f%n", highestHeight);
    System.out.printf("Feminine height average: %.2f%n", (sumHeightF / quantityF));
    System.out.println("Mens number: " + quantityM);

    sc.close();
}