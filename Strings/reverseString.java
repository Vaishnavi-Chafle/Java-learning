import java.util.*;

public class reverseString {

    public static void main(String args[]){
        // Scanner sc = new Scanner(System.in);

        // String input = sc.nextLine();

        // StringBuilder str =  new StringBuilder(input);

        // for(int i=0; i<str.length() /2; i++){

        //     int front = i;
        //     int back = str.length() -1-i;

        //     char frontChar = str.charAt(front);
        //     char backChar = str.charAt(back);

        //     str.setCharAt(front,backChar);
        //     str.setCharAt(back,frontChar);

        // }
        // System.out.println(str);

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        StringBuilder str = new StringBuilder(input);

        int start = 0;
        int end = str.length()-1;

        while(start < end){

            char frontChar = str.charAt(start);
            char backChar = str.charAt(end);

            str.setCharAt(start, backChar);
            str.setCharAt(end, frontChar);
            start++;
            end --;

        }

        System.out.println(str);      
    }
    
}
