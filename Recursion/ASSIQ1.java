public class ASSIQ1 {
    public static void Occurance(int arr[],int key,int i){
        int n=arr.length;
        //base case
        if(i==arr.length){
            return;
        }
        if(arr[i]==key){
            System.out.print(i);
        }
        Occurance(arr, key, i+1);
    }
    public static void main(String args[]){
      int  arr[ ] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
      Occurance(arr, 2, 0);

    }
}
