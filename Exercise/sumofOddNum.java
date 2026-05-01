import java.util.*;

public class sumofOddNum {

    public static int sumofOddnumbers(int n) {
        if (n <= 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }
        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        System.out.println("The sum of odd number up to " + num + " is : " + sumofOddnumbers(num));

    }

}
