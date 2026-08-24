import java.sql.SQLOutput;

void main() {
    Scanner sc = new Scanner(System.in);
    int nEven, sum;
    double avgNEven;

    System.out.print("How many elements will the vector have?");
    int n = sc.nextInt();
    int[] v = new int[n];

    for (int i = 0; i < v.length; i++) {
        System.out.print("Type a number: ");
        v[i] = sc.nextInt();
    }

    sum = 0;
    nEven = 0;

    for (int j = 0; j < v.length; j++) {
        if (v[j] % 2 == 0) {
            nEven++;
            sum += v[j];
        }
    }

    if (nEven == 0){
        System.out.println("No even number");
    }
    else {
        avgNEven = sum / nEven;
        System.out.printf("Even numbers average: %.1f%n", avgNEven);
    }

    sc.close();
}