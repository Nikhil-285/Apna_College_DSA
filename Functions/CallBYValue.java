public class CallBYValue {

    public static void swap(int a,int b) {
        int temp = a;
        a = b;
        b = temp;}
        

    public static void main(String args[]) {
        int a = 5;
        int b = 10;
      swap(a,b);
      System.out.println("A=" + a);
        System.out.println("B=" + b);   //The Values will  not be swapped due to Call BY Value
    }
        

    
}
