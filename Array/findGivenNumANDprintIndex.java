import java.util.*;
public class findGivenNumANDprintIndex {
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        int numbers[] = new int[size];

        for(int i=0; i<numbers.length; i++){
            numbers[i] = sc.nextInt();
        }
        System.out.print("Enter the the number which you want : ");
        int x = sc.nextInt();


        for(int i=0; i<numbers.length; i++){

            if(numbers[i] == x){
                System.out.println("The number " + x + " is present at index : " + i);
            } else{
                System.out.println(".()");        
            }
           
        }

    }
    
}
