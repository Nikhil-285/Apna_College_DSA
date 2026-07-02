public class bubble {
    public static void BubbleSort(int arr[]){
        int n=arr.length;
        //How manyb turns to sort
        for(int turns=0;turns<n-1;turns++){
            //till where to scan
            for(int j=0;j<n-1-turns;j++){
                if(arr[j+1]<arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.err.println();
    }
    public static void main(String args[]){
        int arr[]={4,6,2,5,1,3};
        BubbleSort(arr);
        printarr(arr);
    }
}
