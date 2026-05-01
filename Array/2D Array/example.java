import java.util.*;

public class example {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int colm = sc.nextInt();

        int[][] matrix = new int[row][colm];

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<colm; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<colm; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }


    
}
