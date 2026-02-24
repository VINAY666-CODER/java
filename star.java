import java.util.*;
public class Star11{
	public static void main(String []args){
		
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a number:");
	int n=sc.nextInt();

        for(int i=1;i<2*n;i++){
            int k=i;
            if(i>n) k=2*n-i;
            for(int j=1;j<=k;j++){
                System.out.print("*");
                
            }
            System.out.println();
        }
	}
}