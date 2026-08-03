public class Sum {
    public static int TotalSum(int n){
        if(n==1){
            return 1;
        }
     int sum_nm1=TotalSum(n-1);
      int  summ=n+sum_nm1;
      return summ;

    }
    public static void main(String args[]){
        int n=60;
        System.out.println(TotalSum(n));
    }
}
