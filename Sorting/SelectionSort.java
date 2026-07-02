public class SelectionSort{
    public static void selectsort(int arr[]){
        int n=arr.length;
        //to count how many turns to sort the array
        for(int i=0;i<n-1;i++){
            int Minpos=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[Minpos]){
                    Minpos=j;
                }
           

            }
            int temp=arr[Minpos];
            arr[Minpos]=arr[i];
            arr[i]=temp;
         
            
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]={4,6,2,5,1,3};
        selectsort(arr);
        printarr(arr);
    }
}