//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String original = "abc ABCD abcde ABCDEF";
    String lower = original.toLowerCase();
    String upper = original.toUpperCase();
    String trimmed = original.trim();

    String substring = original.substring(3);
    String substring2 = original.substring(2, 9);
    String replace = original.replace('a', 'x');
    String replace2 = original.replace("bc", "x");
    int indexof = original.indexOf("bc");
    int lastindexof = original.lastIndexOf("bc");


    System.out.println("String original: " + original);
    System.out.println("String com LowerCase: " + lower);
    System.out.println("String com UpperCase: " + upper);
    System.out.println("String com trim: " + trimmed);

    System.out.println("String com substring(2): " + substring);
    System.out.println("String com substring(2, 9): " + substring);
    System.out.println("String com replace(a, x): " + replace);
    System.out.println("String com replace(bc, x): " + replace2);

    System.out.println("String com indexof(bc): " + indexof);
    System.out.println("String com lastindexof(bc): " + lastindexof);


    String original2 = "arroz feijão carne pão";

    String[] vetor = original2.split(" ");

    System.out.println(vetor[0]);
    System.out.println(vetor[1]);
    System.out.println(vetor[2]);
}
