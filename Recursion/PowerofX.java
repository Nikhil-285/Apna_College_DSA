public class PowerofX {
    // public static int power(int x,int n){
    //     if(n==0){
    //         return 1;
    //     }
    //     int pnm1=power(x, n-1);
    //     int pn=x*pnm1;
    //     return pn;
    // }


    public static int optimisepower(int x,int n){

        if(n==0){
            return 1;
        }
        int halfpower=optimisepower(x, n/2);
        int halfpowersq=halfpower*halfpower;//Only of we store the recursive function inn a variable then only it will be O(logn)
        if(n%2!=0){
            halfpowersq=x*halfpowersq;
        }
        return halfpowersq;
    }
    public static void main(String args[]){
      System.out.println(optimisepower(2, 10));
    }
}
