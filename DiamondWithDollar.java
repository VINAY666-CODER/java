
   /*
  ***
 *****
***$***
 *****
  ***
   */


class DiamondWithDollar {
    public static void main(String[] args) {

        int n = 4; // middle row = 7 stars

        
        for (int i = 1; i <= n; i++) {

            // spaces
            for (int s = n; s > i; s--) {
                System.out.print(" ");
            }

            // stars with $
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (i == n && j == i) {
                    System.out.print("$");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }

        // lower half
        for (int i = n - 1; i >= 1; i--) {

            // spaces
            for (int s = n; s > i; s--) {
                System.out.print(" ");
            }

            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
