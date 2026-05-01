import java.util.*;

public class pyramid {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        // simple pyramid

        // for(int i=1; i<=row; i++){
        //     for(int j=1; j<=row-i; j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     for(int j=1; j<i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //Inverted pyramid

        // for(int i=1; i<=row; i++){
        //     for(int j=1; j<i; j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=i; j<=row; j++){
        //         System.out.print("*");
        //     }
        //     for(int j=i; j<row; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // for(int i=1; i<=row; i++){
        //     for(int j=1; j<i; j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=i; j<=row; j++){
        //         if(j != row){
        //             System.out.print("* ");
        //         } else{
        //             System.out.print("*");
        //         }
                
        //     }
        //     System.out.println();
        // }

        // normal pyramid
        for(int i=1; i<=row; i++){
            for(int j=i; j<row; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                if(j != i){
                    System.out.print("* ");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    
}
