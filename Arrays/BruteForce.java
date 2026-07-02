
//this is Brute force
//Here Time Complexity becomes O(n^3) Which is bad thats why another better approach is PREFIX SUM

public class BruteForce {
    public static void Maxsum(int arr[]){
       
        int Maxxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                 int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=arr[k];
                    
                }
                System.out.println(sum);
                if(Maxxsum<sum){
                    Maxxsum=sum;
                }
            }
        }

      System.out.println("Max sum:"+Maxxsum);
        }
        public static void main(String args[]){
            int arr[]={2,4,6,8,10};
            Maxsum(arr);
        }
    }


