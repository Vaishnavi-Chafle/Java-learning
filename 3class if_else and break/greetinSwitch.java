
import java.util.*;
public class greetinSwitch {
    public static void main(String args[]){

        // System.out.println("1. Press 1 to Hello\n2. Press 2 to Namaste\n3. Press 3 to Bonjour.\n4. Press 4 to Exit");
        // Scanner sc = new Scanner(System.in);
        // int choice = sc.nextInt();

        // switch(choice){
        //     case 1 : System.out.println("Hello");
        //     break;
        //     case 2 : System.out.println("Namaste");
        //     break;
        //     case 3 : System.out.println("Bonjour");
        //     break;
        //     default : System.out.println("Exit.............");

        Scanner sc = new Scanner(System.in);
        String greetings = sc.nextLine();
        String name = sc.nextLine();

        System.out.println(greetings + "! My name is " + name + ". I am a great coder.");

        
    }
    
}
