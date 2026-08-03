import java.util.*;
public class SpiralMat {
    public static void Printspiral(int matrix[][]){
        int startrow=0;
        int startcol=0;
        int endrow=matrix.length-1;
        int endcol=matrix[0].length-1;

        while(startrow<=endrow && startcol<=endrow){
            //print top
            for(int j=startcol;j<=endcol;j++){
                System.out.print(matrix[startrow][j]+" ");
            }
            //print right
            for(int i=startrow+1;i<=endrow;i++){
                System.out.print(matrix[i][endcol]+" ");

            }
            //print bottom
            for(int j=endcol-1;j>=startcol;j--){
                //Special case so that values dont get repeated
                if(startrow==endrow){
                    break;
                }
                System.out.print(matrix[endrow][j]+" ");
            }
            //print left
            for(int i=endrow-1;i>=startrow+1;i--){
              //Special case so that values dont get repeated
                if(startcol==endcol){
                    break;
                }
                System.out.print(matrix[i][startcol]+" ");
            }
            startrow++;
            endrow--;
            startcol++;
            endcol--;
        }
        System.out.println();
    }
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int matrix[][]=new int[4][4];
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
            matrix[i][j]=sc.nextInt();
        }
    }
     for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
            System.out.print(matrix[i][j]);
        }
        System.out.println();
    }
    Printspiral(matrix);
sc.close();
    }
}
