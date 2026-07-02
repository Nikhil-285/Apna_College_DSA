public class Assg1 {
    public static void Repeated(int arr[]){
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println("Repeated element is :"+arr[i]);
                    found=true;
                    return;
                }
            }
        }
        if(!found){
            System.out.print("No element Repeated");
        }
    }
    //Question no.4(Trapped RainWater)
    public static int TrappedRainWater(int height[]){
        int n=height.length;
        int leftmax[]=new int[n];
        leftmax[0]=height[0];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }
        int rightmax[]=new int[n];
        rightmax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            rightmax[i]=Math.max(height[i],rightmax[i+1]);
        }
        //Waterlevel
        int TrappedWater=0;
        for(int i=1;i<n;i++){
            int Waterlevel=Math.min(leftmax[i],rightmax[i]);
            TrappedWater+=Waterlevel-height[i];
        }
        return TrappedWater;

    }
    public static void main(String args[]){
        //int arr[]={1,2,5,9,3,6};
        //Repeated(arr);
        int height[]={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(TrappedRainWater(height));
    }
}
