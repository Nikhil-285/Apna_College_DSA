

public class Hallow_Rect {
    public static void hollow_rectangle(int no_rows,int no_cols){
    for(int i=1;i<=no_rows;i++){

        
        for(int j=1;j<=no_cols;j++){
            if(i==1 || i==no_rows || j==1 || j==no_cols){
                System.out.print("*" );
            }else{
                System.err.print(" ");
            }
        }
        System.out.println();
    }

    }
    public static void main(String args[]){
    hollow_rectangle(4,5 );

    }
}
