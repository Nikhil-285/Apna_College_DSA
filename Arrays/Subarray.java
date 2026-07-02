public class Subarray {
    public static void Subarrr(int arr[]){
      //to find total number of subarrays
      int ts=0;

        for(int i=0;i<arr.length;i++){
            //int start=i; we get the start element
            for(int j=i;j<arr.length;j++){
                //int end=j; here we get last ie end element
                for(int k=i;k<=j;k++){
                 System.out.print(arr[k]+" ");//Prinnts Subarray
                 
                }
                ts++;
                
                System.out.println();
            }
            System.out.println();
        }
        System.out.print("Total Subarrays:"+ts);
    }
    public static void main(String args[]){
        int arr[]={2,4,6,8,10};
        Subarrr(arr);
    }
}
