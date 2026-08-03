public class Tiling {
    public static int TilingProblem(int n){
        //Base case
        if(n==0 || n==1){
            return 1;
        }
        //For vertical choice
        int fnm1=TilingProblem(n-1);
        //For horizontal choice
        int fnm2=TilingProblem(n-2);
        //Total ways
        int fn=fnm1+fnm2;
        return fn;
    }
    public static void main(String args[]){
        System.out.println(TilingProblem(4));

    }
}
