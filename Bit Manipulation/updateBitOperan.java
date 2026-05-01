public class updateBitOperan {
    public static void main(String args[]){
        int  n = 5;
        int pos = 2;

        int input = 0;

        int bitMask = 1<<pos;
        if(input == 1){

            int newNum = bitMask | n;
            System.out.println(newNum);
        } else{
            int notBitMask = ~(bitMask);
            int newNum = notBitMask & n;
            System.out.println(newNum);
        }
    }
    
}
