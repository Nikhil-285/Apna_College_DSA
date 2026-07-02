public class KadaneAlgo{

    public static void kadanes(int arr[]){
        int maxsum=Integer.MIN_VALUE;
        int currsum=0;
        for (int i=0;i<arr.length;i++){
            currsum+=arr[i];
          
            maxsum=Math.max(currsum,maxsum);
              if(currsum<0){
                currsum=0;
            }
            System.out.println(currsum);
        }
            System.out.println("MaxSum of Subarray is:"+maxsum);
    }
    public static void main(String args[]){
        int arr[]={-2,-3,4,-1,-2,1,5,-3};
        kadanes(arr);
    }
}