import java.util.*;

public class multiply2num {

    public static long calculateProduct(int num1, int num2){

        return num1*num2;
    }

    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        long result = calculateProduct(a, b);
        System.out.println("The product of two numbers is :" + result);

    }
    
}
