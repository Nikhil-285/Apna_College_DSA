public class Num {
    public static void PRintnum(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        PRintnum(n-1);
    }

    //to print numbers in increasing order!!!!  
    public static void PrintIncr(int n){
       
            if(n==1){
                System.out.print(n+" ");
                return;
            }
             PrintIncr(n-1);
            System.out.print(n+" ");

    }
    public static void main(String args[]){
        int n=10;
        PrintIncr(n);
    }
}
