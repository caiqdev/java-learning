void main() {
    Scanner sc = new Scanner(System.in);
    int highestYO, position;
    System.out.print("How many persons you'll type? ");
    int n = sc.nextInt();
    Person[] p = new Person[n];


    for (int i = 0; i < p.length; i++) {
        sc.nextLine();
        System.out.println("Details of " + i + 1 + " person:");
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Years Old: ");
        int yO = sc.nextInt();

        p[i] = new Person(name, yO);
    }

    highestYO = p[0].getyO();
    position = 0;
    for (int j = 1; j < p.length; j++) {
        if (highestYO < p[j].getyO()){
            highestYO = p[j].getyO();
            position = j;
        }
    }

    System.out.println("Older person: " + p[position].getName());

    sc.close();
}