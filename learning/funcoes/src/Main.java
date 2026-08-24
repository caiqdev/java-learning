//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite tres numeros: ");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();

    int higher = maior(a, b, c);

    ShowResult(higher);

    sc.close();
}

public static int maior(int num1, int num2, int num3) {
    int aux;
    if (num1 > num2 && num1 > num3){
        aux = num1;
    } else if (num2 > num3){
        aux = num2;
    } else {
        aux = num3;
    }
    return aux;
}

public static void ShowResult(int higher) {
    System.out.println("Maior = " + higher);
}
