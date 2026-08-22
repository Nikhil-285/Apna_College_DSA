public class Sudoku {
    public static boolean isSafe(int sudoku[][],int row,int col,int digits){
        //There are three main conditions to check
        //1)in row 2)in column 3)in grid
        //in row
        for(int i=0;i<9;i++){
            if(sudoku[i][col]==digits){
                return false;
            }
        }
        //for columns
        for(int j=0;j<9;j++){
            if(sudoku[row][j]==digits){
                return false;
            }
        }
        //for grids
        int startrow=(row/3)*3;
        int startcol=(col/3)*3;
        for(int i=startrow;i<startrow+3;i++){
            for(int j=startcol;j<startcol+3;j++){
                if(sudoku[i][j]==digits){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean sudokuSolver(int sudoku[][],int row,int col){
        //base case
        if(row==9){
            return true;
        }

        //recursion
        int nextrow=row;
        int nextcol=col+1;
        if(nextcol==9){
            nextrow=row+1;
            nextcol=0;

        }
        if(sudoku[row][col]!=0){
            return sudokuSolver(sudoku, nextrow, nextcol);
        }
        for(int digits=1;digits<=9;digits++){
            if(isSafe(sudoku,row,col,digits)){
                sudoku[row][col]=digits;
                if(sudokuSolver(sudoku, nextrow, nextcol)){  //If solution exists!!
                    return true;
                }
                sudoku[row][col]=0;  //If solution does not exist for rest of sudoku!!!
            }
        }
        return false;
    }
    public static void PrintSudoku(int sudoku[][]){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                System.out.print(sudoku[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int sudoku[][]={{0,0,8,0,0,0,0,0,0},
    {4,9,0,1,5,7,0,0,2},
{0,0,3,0,0,4,1,9,0},
{1,8,5,0,6,0,0,2,0},
{0,0,0,0,2,0,0,6,0},
{9,6,0,4,0,5,3,0,0},
{0,3,0,0,7,2,0,0,4},
{0,4,9,0,3,0,0,5,7},
{8,2,7,0,0,9,0,1,3}};
     if(sudokuSolver(sudoku, 0, 0)) {
        System.out.println("Solution exists!");
        PrintSudoku(sudoku);
     }  else{
        System.out.println("Solution does not exist!!");
     } 

    }
}
