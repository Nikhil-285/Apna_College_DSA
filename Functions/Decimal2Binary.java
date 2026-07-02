public class Decimal2Binary {
    public static void Decimal(int n){
        int mynum=n;
     int pow=0;
     int binum=0;
     while(n>0){
        int rem=n%2;
        binum=binum + rem*(int)Math.pow(10, pow);
        pow++;
        n=n/2;
     }
     System.out.println("Binary of"+mynum+"is:"+binum);


    }

    public static void main(String args[]){
    
     Decimal(10);    

    }
}
