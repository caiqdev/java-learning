void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a file path: ");
    String strPath = sc.nextLine();

    File path = new File(strPath);

    System.out.println("getName: " + path.getName());
    System.out.println("getName: " + path.getParent());
    System.out.println("getName: " + path.getPath());

    sc.close();
}