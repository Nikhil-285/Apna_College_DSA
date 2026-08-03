public class PairFriend {
    public static int Friends(int n){
        //Base case
        if(n==1 ||n==2){
            return n;
        }
        //Choice
        //Single
        int fnm1=Friends(n-1);
        //Pairs
        int fnm2=Friends(n-2);
        int pairchoices=(n-1)*fnm2;
        int totalways=fnm1+pairchoices;
        return totalways;
    }
    public static void main(String args[]){
     System.out.println(Friends(3));
    }
}
