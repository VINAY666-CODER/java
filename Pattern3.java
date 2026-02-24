class Pattern3 {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            if (i < 4) {
                System.out.println("*");
            } else {
                for (int j = 1; j <= 4; j++) {
                    System.out.print("* ");
                }
            }
        }
    }
}