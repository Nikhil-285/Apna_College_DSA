public class EvenOdd {
    // public static void Bitevenodd(int n){
    //     int bitmask=1;
    //     if((n & bitmask)==0){
    //        System.out.println("The number is even!!");
    //     }
    //     if((n & bitmask)==1){
    //         System.out.println("The number is odd!!");
    //     }
    // }

    //getith bit
    public static int getith(int n,int i){
       int bm=1<<i;
       if((n & bm)!=1){
        return 1;
       }else{ 
        return 0;
       }
    }
    //setith bit
    public static int setith(int n,int i){
        int bitmsk=1<<i;
        return n | bitmsk;
    }

    //clearith bit
    public static int clearith(int n,int i){
        int btmsk=~(1<<i);
        return n&btmsk;
    }
    public static void main(String args[]){
      
    //    Bitevenodd(15);
    //    Bitevenodd(10);
       System.out.println(clearith(10, 1));
    }
}
