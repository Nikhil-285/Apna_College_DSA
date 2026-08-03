import java.util.*;
public class FindNum {
    public static int Findlarget(int matrix[][]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]>largest){
                    largest=matrix[i][j];
                }
            }
        }
        return largest;
    }
    public static int FindSmallest(int matrix[][]){
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]<smallest){
                    smallest=matrix[i][j];
                }
            }
        }
        return smallest;

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
   int matrix[][]=new int[3][3];
   for(int i=0;i<matrix.length;i++){
    for(int j=0;j<matrix[0].length;j++){
        matrix[i][j]=sc.nextInt();
    }
   }
   //printing matrix
   for(int i=0;i<matrix.length;i++){
    for(int j=0;j<matrix[0].length;j++){
        System.out.print(matrix[i][j]+" ");
    }
    System.out.println();
   }

   System.out.println(FindSmallest(matrix));
   sc.close();
    }
    
}
