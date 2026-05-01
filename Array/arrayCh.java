import java.util.*;

public class arrayCh {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        char[] ch = new char[size];

        for(int i=0; i<ch.length; i++){
            System.out.println(ch[i]);      // prints the empty string
        }

        for(int i=0; i<ch.length; i++){
            ch[i] = sc.next().charAt(0);
        }
        for(int i=0; i<ch.length; i++){
            System.out.println(ch[i]);
        }

    }
    
}
