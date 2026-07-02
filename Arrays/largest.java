
public class largest {
  public static int getLargest(int arr[]){
    int largest=Integer.MIN_VALUE;
    for (int i=0;i<arr.length;i++){
        if(largest<arr[i]){
            largest=arr[i];
        }
    }
    return largest;
  } 
  public static void main(String args[]){
    int arr[]={10,30,40,20,5,7};
    System.out.println("The largest element is:"+getLargest(arr));
    
  } 
}
