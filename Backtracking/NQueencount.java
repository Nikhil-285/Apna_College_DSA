public class NQueencount {
     public static boolean isSafe(char board[][],int row,int col){
        //vertical condition
             for(int i=row-1;i>=0;i--){
                if(board[i][col]=='Q'){
                    return false;
                }
             }
        //leftDiagonal condition
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                    return false;
                }
        }

        //RightDiagonal condition
        for(int i=row-1,j=col+1;i>=0 && j<board.length;i--,j++){
             if(board[i][j]=='Q'){
                    return false;
                }
        }
        return true;
    }
    public static void nQueens(char board[][],int row){
      
        if(row==board.length){
            count++;
          printBoard(board);
          return;
        }
        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
            nQueens(board, row+1);//function call
            board[row][j]='X';//Backtracking step
            }
        }
    }
    public static void printBoard(char board[][]){
       
        System.out.println("---------------Board--------------");
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]+" ");

            }
            System.out.println();
            
        }
       

    }
    static int count=0;
    public static void main(String args[]){
        count=0;
        int n=5;
        char board[][]=new char[n][n];
        //initialise the board values
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                board[i][j]='X';
            }
        }
        nQueens(board,0);//0th row
        System.out.print("Total Number of solution is:"+count);
       
    }
}
