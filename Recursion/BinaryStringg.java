public class BinaryStringg {
    public static void BinString(int n,int lastplace,String str){
        if(n==0){
            System.out.println(str);
            return;
        }
        //kaam
        BinString(n-1, 0, str+"0");
        if(lastplace==0){
            BinString(n-1, 1, str+"1");
        }

    }
    public static void main(String args[]){
        BinString(5, 0, "");

    }
}
