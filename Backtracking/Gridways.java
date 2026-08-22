public class Gridways {
    public static int findGridways(int i,int j,int n,int m){
        if(i==n-1 && j==m-1){
            return 1;
        }else if(i==n || j==m){
            return 0;
        }
        int w1=findGridways(i, j+1, n, m);//For right move
        int w2=findGridways(i+1, j, n, m);//For down moves
        return w1+w2;
    }
    public static void main(String args[]){
        
        System.out.println(findGridways(0, 0, 5, 5));
    }
}
