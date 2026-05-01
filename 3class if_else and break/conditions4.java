import java.util.*;

public class conditions4 {
    public static void main(String[] args) {
        System.out.println("1. press 1 to namaste\n2. press 2 to Hello.\n3. press 3 to Bonjour.\n4. press anything to exit");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        if(choice == 1){
            System.out.println("Namaste");
        } else if (choice == 2){
            System.out.println("Hello");
        } else if (choice == 3){
            System.out.println("Bonjour");
        } else{
            System.out.println("Exit.......");
        }
    }
    
}
