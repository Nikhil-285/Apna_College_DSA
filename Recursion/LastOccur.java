public class LastOccur {
    public static int lastoccurance(int arr[],int target,int i){
        if(i==arr.length-1){
            return -1;
        }
         int isfound=lastoccurance(arr, target, i+1);
         if(isfound!=-1){
            return isfound;
         }
         if(arr[i]==target){
            return i;
         }
         return isfound;
    }
    public static void main(String args[]){
        int arr[]={8,3,6,9,5,10,2,5,3};
        System.out.println(lastoccurance(arr, 5, 0));

    }
}
