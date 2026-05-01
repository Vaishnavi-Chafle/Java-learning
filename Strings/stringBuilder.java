
public class stringBuilder {

    public static void main(String args[]){

        StringBuilder sb = new StringBuilder("sad");

        // char at index 0
        System.out.println(sb.charAt(0));

        // set char at index 0
        sb.setCharAt(0,'b');
        System.out.println(sb);
        

        // insert

        StringBuilder name = new StringBuilder("Chafle");
        name.insert(0,"V");
        System.out.println(name);

        //delet
        name.delete(0,1); // ending index is exclusive
        System.out.println(name);

        // append
        StringBuilder appends = new StringBuilder("h");
        appends.append("e");  // str = str + "e"
        appends.append("l");  // str = str + "l"
        appends.append("l");
        appends.append("oo");
        System.out.println("The appends result : " + appends);

        // NOTE : In case of SB the changes are made in the same stringBuilder
        // but in case of string in each operateion the new string is formed 
    }
    
}
