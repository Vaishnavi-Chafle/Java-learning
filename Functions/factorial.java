import java.util.*;

public class factorial {

    public static void calculateFactorial(int n){

        if(n < 0){
            System.out.println("Invalid Input");
            return;
            
        }

        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = fact * i;

        }
        System.out.println("The factorial of " + n +" is :" + fact);
        return;

    }
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        calculateFactorial(num);

    }
    
}
