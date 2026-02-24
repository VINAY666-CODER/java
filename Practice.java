class Practice {
    public static void main(String[] args) {   
        int n = 4;

        for (int i = 1; i <= n; i++) { // rows
            for (int j = 1; j <= i; j++) { // columns
                if (j == 2 || j == 1)||j==n { // second row or diagonal
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // spaces for hollow
                }
            }
            System.out.println(); // move to next row
        }
    }
}
