public class Quicksort {
    public static void Printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void quicksort(int arr[],int si,int ei){
        //Base case
        if(si>ei){
            return;
        }


        int pidx=partition(arr,si,ei);
        quicksort(arr, si, pidx-1);//left part
        quicksort(arr, pidx+1, ei);//right part
    }
    public static int partition(int arr[],int si,int ei){
        int pivot=arr[ei];
        int i=si-1;//to make place for elements smaller than pivot

        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp=pivot;
                arr[ei]=arr[i];
                arr[i]=temp;

                return i;


    }
    public static void main(String args[]){
        int arr[]={6,3,9,8,2,5};
        quicksort(arr, 0, 5);
        Printarray(arr);
    }
}
