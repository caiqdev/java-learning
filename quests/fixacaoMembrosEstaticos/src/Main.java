import java.sql.SQLOutput;

void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("What is the dollar price? ");
    double dollar = sc.nextDouble();

    System.out.print("How many dollars will be bought? ");
    double quantity = sc.nextDouble();

    System.out.printf("Amount to be paid in reais = %.2f%n", CurrencyConverter.PaymentTotal(dollar, quantity));

    sc.close();
}