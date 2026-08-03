public class Mergesort {
   
    public static void MergeSort(int arr[],int si,int ei){
        //Base case
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;//(si+ei)/2
        MergeSort(arr, si, mid);
        MergeSort(arr, mid+1, ei);
        Merge(arr, mid, si, ei);
    }
    public static void Merge(int arr[],int mid,int si,int ei){
        int temp[]=new int[ei-si+1];//+1 is imp as array index start from 0
        int i=si;//iterator for left part
        int j=mid+1;//iterator for right part
        int k=0;//iterator for temp array
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
                k++;
            }else{
                temp[k]=arr[j];
                j++;
                k++;
            }
        }
        //for leftover elements of left part
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        //for right part
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //Copying elements to original array
        for(i=si,k=0;k<temp.length;k++,i++){
            arr[i]=temp[k];

        }
    }
     public static void Printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[]={6,3,9,5,2,8};
        MergeSort(arr, 0, arr.length-1);
        Printarray(arr);

    }
}
