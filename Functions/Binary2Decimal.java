public class Binary2Decimal {

public static void Binary(int binum){
    int mynum=binum;
    int pow=0;
    int decnum=0;
    while(binum>0){
        int lastD=binum%10;
        decnum=decnum+(lastD*(int)Math.pow(2, pow));
        pow++;
        binum=binum/10;
    }
    System.out.println("decimal of"+ mynum +"is:"+ decnum);
}

    public static void main(String args[]){
    Binary(1010011);
    }
}
