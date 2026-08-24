void main() {
    Scanner sc = new Scanner(System.in);
    int nPares;

    System.out.print("How many numbers you'll type? ");
    int n = sc.nextInt();
    int[] numbers = new int[n];

    nPares = 0;
    for (int i = 0; i < numbers.length; i++) {
        System.out.print("Type a number: ");
        numbers[i] = sc.nextInt();
    }

    System.out.println("Even numbers:");
    for (int k = 0; k < numbers.length; k++) {
        if (numbers[k] % 2 == 0) {
            nPares++;
            System.out.print(numbers[k] + "\t");
        }
    }

    System.out.println();
    System.out.printf("Amount even numbers: %d", nPares);

    sc.close();
}