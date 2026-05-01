import java.util.*;

public class basicsString {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        // String declaration 
        // String name = "Vaishnavi";
        // String sentence = "My name is Vaishnavi chafle";

        // if you want to take the input as sentence then use nextLine. for single word we can use sply next
        // String name1 = sc.nextLine();
        // System.out.println("Your name is : " + name1);

        //Concatenation
        String firstName = "Vaishnavi";
        String lastName = "Chafle";
        String fullName = firstName + " " + lastName;
        System.out.println("concatenation result :" + fullName);

        // string functions
        System.out.println("length : " + fullName.length());
        for(int i=0; i<fullName.length(); i++){

            System.out.println("char at index " + i + " : " + fullName.charAt(i));
        }

        // compare
        String name1 = "Vaishnavi";
        String name2 = "Vaishnavi";

        //s1 > s2 --> return +ve value
        // s1 == s2 --> return 0
        // s1 < s2  --> return -ve value

        // if(name1.compareTo(name2) == 0){
        //     System.out.println("String are equal");

        // } else{
        //     System.out.println("stringa are not equal");
        // }

        // if(name1 == name2){
        //     System.out.println("strings are equal");
        // } else{
        //     System.out.println("String are not equal");
        // }

        // NOTE : For daily use we use the compareTo bcz == is fail in most of the cases that we 
        //can not realize

        // Example :
        if(new String("Vaishnavi") == new String("Vaishnavi")){

            System.out.println("strings are equal");
        } else{
            System.out.println("strings are not equal");
        }


        // substring
        String sentence = "My name is vaishnavi chafle";
        String name = sentence.substring(11,20); // endingIndex is exclusive
        System.out.println("The sustring part is : " + name);



    }
    
}
