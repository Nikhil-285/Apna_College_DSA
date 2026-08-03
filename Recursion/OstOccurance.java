public class OstOccurance {
    // public static int Occurance(int arr[],int target){
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i]==target){
    //             return i;
                
    //         }
    //     }
    //     return -1;
    // }
   
    //Using Recursion concept
    public static int FirstOccur(int arr[],int target,int i){
        if(i==arr.length){
            return -1;
        }
    if(arr[i]==target){
        return i;
    }
    return FirstOccur(arr, target, i+1);
    }
    public static void main(String args[]){
        int arr[]={2,2,1,5,2,6,8,5};
        int target=51;
        System.out.println(FirstOccur(arr, target, 0));
       
       
    }
}
