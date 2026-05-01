import java.util.*;

public class binaryTriangle {
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();

        for(int i=1; i<=row; i++){
            for(int j=1; j<=i; j++){
                if((i+j) %2 ==0){
                    System.out.print((j != i)? "1 " : "1");

                }else{
                    System.out.print((j != i)? "0 " : "0");
                }
            }
            System.out.println(" ");
        }

    }
    
}
