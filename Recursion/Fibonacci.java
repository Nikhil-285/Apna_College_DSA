public class Fibonacci {
    public static int fibonacci(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int fibo_nm1=fibonacci(n-1);
        int fibo_nm2=fibonacci(n-2);  //Have trust that rreccursion will find these values on its own
        //Follow this approacch to solve the problem
        int fibo_n=fibo_nm1+fibo_nm2;
        return fibo_n;
    }
    public static void main(String args[]){
        int n=8;
        System.out.println(fibonacci(n));
    }
}
