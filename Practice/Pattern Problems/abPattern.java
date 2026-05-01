
import java.util.*;

public class abPattern {
    public static void main(String srga[]){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        for(int i=1; i<=row; i++){

            char ch = 'A';
            for(int j=1; j<=i; j++){
                if(j != i){
                    System.out.print(ch + " ");
                }else{
                    System.out.print(ch);
                }
                ch++;   
            }
            System.out.println();
        }
    }
    
}
