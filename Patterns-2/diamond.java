public class diamond {
    public static void Diamond(int n){
     for(int i=1;i<=n;i++){
     
        //Spaces
        for(int j=1;j<=(n-i);j++){
          System.out.print(" ");
        }
        //Stars
        for(int j=1;j<=(2*i)-1;j++){
            System.out.print("*");
        }
    
        
        System.out.println();
     }

     //for its mirroe image
     for(int i=n;i>=1;i--){
      
         //Spaces
        for(int j=1;j<=(n-i);j++){
          System.out.print(" ");
        }
        //Stars
        for(int j=1;j<=(2*i)-1;j++){
            System.out.print("*");
        }
        //Spaces
        
        System.out.println();
     }
    }
    public static void main(String args[]){
      
        Diamond(5);
    }
}
