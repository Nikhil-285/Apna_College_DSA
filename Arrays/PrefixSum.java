public class PrefixSum {

    
        public static void Maxsum(int arr[]){
       int prefixarr[]=new int[arr.length];
        int Maxxsum=Integer.MIN_VALUE;

//Creating Prefix Sum Array
         prefixarr[0]=arr[0];
        for(int i=1;i<arr.length;i++){
        prefixarr[i]=prefixarr[i-1]+arr[i];
        }


        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                 

            if (i==0){
                sum=prefixarr[j];
           }else{
               sum=prefixarr[j]-prefixarr[i-1];
           
           }
               
                System.out.println(sum);
                if(Maxxsum<sum){
                    Maxxsum=sum;
                }
            }
        }

      System.out.println("Max sum:"+Maxxsum);
        }
    
    public static void main(String args[]){
     int arr[]={1,-2,6,-1,3};
     Maxsum(arr);

    }
}
