import java.util.*;

public class arrayStr {

    public static void main(String args[]){

        Scanner sc =  new Scanner(System.in);

        int size = sc.nextInt();
        String name[] = new String[size];

        for(int i=0; i<name.length; i++){
            System.out.println(name[i]);
        }
        
        for(int i=0; i<name.length; i++){
            name[i] = sc.next();
        }

        for(int i=0; i<name.length; i++){
            System.out.println(name[i]);
        }

    }
    
}
