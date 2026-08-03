public class IfArrSort {
    public static boolean isSorted(int arr[],int i){//i is the starting point
       if(i==arr.length-1){
        return true;
       }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);

    }
    public static void main(String args[]){
        int arr[]={1,2,3,41,5,6};
        System.out.println(isSorted(arr, 0));
    }
}
