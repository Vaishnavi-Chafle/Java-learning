public class PrintSumOfNaturalNum {

    public static void printSum(int n, int sum){

        if(n <= 0){
            System.out.println(sum);
            return;           
        }

        sum += n;
        printSum(n-1, sum);
        System.out.println(sum + " " + n);

    }
    public static void main(String[] args){
        int sum = 0;
        int n = 5;
        printSum(n,sum);    
    }
}
