void main() {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int o = sc.nextInt();

    int[][] mat = new int[n][o];

    for (int i = 0; i < mat.length; i++) {
        for (int j = 0; j < mat[i].length; j++) {
            mat[i][j] = sc.nextInt();
        }
    }

    int nSearch = sc.nextInt();

    for (int i = 0; i < mat.length; i++) {
        for (int j = 0; j < mat[i].length; j++) {
            if (nSearch == mat[i][j]) {
                System.out.println("Position " + i + "," + j + ":");

                if (j > 0)
                    System.out.println("Left: " + mat[i][j - 1]);
                if (j < mat[i].length - 1)
                    System.out.println("Up: " + mat[i][j + 1]);
                if (i > 0)
                    System.out.println("Right: " + mat[i - 1][j]);
                if (i < mat.length - 1)
                    System.out.println("Down: " + mat[i + 1][j]);
            }
        }
    }

    sc.close();
}