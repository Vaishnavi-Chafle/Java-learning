import java.util.*;

public class serchNUmReturnIndices {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int colm = sc.nextInt();

        int[][] matrix = new int[row][colm];

        for(int i=0; i<row; i++){
            for(int j=0; j<colm; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter the number which you want to search : ");
        int choice = sc.nextInt();

        boolean flag = false;

        for(int i=0; i<row; i++){
            for(int j=0; j<colm; j++){
                if(matrix[i][j] == choice){
                    flag = true;
                    System.out.println(i + ", "+j);
                    break;
                }
            }
        }
        if(!flag){
            System.out.println("The number not exist in the matrix");
        }
        
    }
    
}
