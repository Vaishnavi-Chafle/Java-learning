
public class array1 {
    public static void main(String args[]){
        
        int marks[] = new int[5];

        for(int i=0; i<marks.length; i++){
            System.out.println(marks[i]);
        }

        marks[0] = 78;
        marks[1] = 94;
        marks[2] = 82;
        marks[3] = 82;
        marks[4] = 82;

        for(int i=0; i<marks.length; i++){
            System.out.println(marks[i]);

        }
    }
    
}
