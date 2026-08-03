public class StaircaseSearch {
    public static boolean Staircase(int matrix[][],int target){
        //Column wise TopRight Approach


        // int row=0;
        // int col=matrix[0].length-1;
        // while(row<matrix.length && col>=0){
        //     if(matrix[row][col]==target){
        //         System.out.println("Target Found at loc:("+ row+","+col+")");
        //         return true;
        //     }else if(target<matrix[row][col]){
        //       col--;
        //     }else{
        //         row++;
        //     }
        // }

        //Bottom up Approach
        int row=matrix.length-1;
        int col=0;
        while(row>=0 && col<matrix[0].length){
            if(matrix[row][col]==target){
                System.out.println("Target Found at loc:("+ row+","+col+")");
                return true;
            }else if(target>matrix[row][col]){
                col++;
            }else{
                row--;
            }
        }
        System.out.println("Target not found!!");
        return false;
    }
 public static void main(String args[]){
    int matrix[][]={{10,20,30,40},
                    {15,25,35,45},
                     {27,29,37,48},
                    {32,33,39,50}};
    int target=30;   
    Staircase(matrix, target);             
 }
}
