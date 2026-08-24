void main() {
    Scanner sc = new Scanner(System.in);

    double heightavg, heightsum;
    int nmenores;

    System.out.print("How many persons you'll be type? ");
    int n = sc.nextInt();

    Person[] p = new Person[n];

    for (int i = 0; i < p.length; i++) {
        sc.nextLine();
        System.out.println((i + 1) + " person data:");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Years old: ");
        int yearsold = sc.nextInt();

        System.out.print("Height: ");
        double height = sc.nextDouble();

        p[i] = new Person(name, yearsold, height);
    }

    System.out.println();

    heightsum = 0;
    nmenores = 0;
    for (int j = 0; j < p.length; j++) {
        if (p[j].getYearsOld() < 16)
            nmenores++;
        heightsum += p[j].getHeight();
    }
    heightavg = heightsum / p.length;
    System.out.printf("Height average: %.2f%n", heightavg);

    double percentualMenores = ((double)nmenores / p.length) * 100;
    System.out.printf("Persons 16y'o less: %.2f%n", percentualMenores);

    for (int k = 0; k < p.length; k++) {
        if (p[k].getYearsOld() < 16) {
            System.out.println(p[k].getName());
        }
    }

    sc.close();
}