/* *******
 ***** 
  ***  
   *   
  ***  
 ***** 
******* */





public class Diamond {
    public static void main(String[] args) {

        int n = 8;
        int sp = 0;
        int st = 7;

       
        for (int i = 1; i <= n; i++) {

            
            for (int j = 1; j <= sp; j++) {
                System.out.print(" ");
            }

           
            for (int k = 1; k <= st; k++) {
                System.out.print("*");
            }

            System.out.println();
            sp++;
            st -= 2;
        }


        sp = n - 2;
        st = 3;

        for (int i = 1; i <= n - 1; i++) {

            
            for (int j = 1; j <= sp; j++) {
                System.out.print(" ");
            }

          
            for (int k = 1; k <= st; k++) {
                System.out.print("*");
            }

            System.out.println();
            sp--;
            st += 2;
   
        }
    }
}