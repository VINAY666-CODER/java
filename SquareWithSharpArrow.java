     /*
      **
      ***
*** *** ****
*** *** *****
*** *** ****
      ***
      **
      */
class SquareWithSharpArrow {
    public static void main(String[] args) {

        int square = 3;
        int arrow = 3;

    
        for (int i = 1; i <= arrow; i++) {
            for (int s = 1; s <= square * 2; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <= square; i++) {

            for (int j = 1; j <= square; j++) {
                System.out.print("*");
            }

            System.out.print(" ");

            for (int j = 1; j <= square; j++) {
                System.out.print("*");
            }

            System.out.print(" ");
            for (int j = 1; j <= arrow + 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
        for (int i = arrow; i >= 1; i--) {
            for (int s = 1; s <= square * 2; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

