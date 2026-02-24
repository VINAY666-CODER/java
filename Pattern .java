class Patternr{
    public static void main(String[] args) {

        int n = 4, space = 3, st = 1;

        for (int i = 1; i <= n; i++) {

            // spaces
            for (int s = 1; s <= space; s++) {
                System.out.print(" ");
            }

            // increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
            space--;
        }
    }
}
