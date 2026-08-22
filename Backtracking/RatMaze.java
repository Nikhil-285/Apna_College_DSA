public class RatMaze {
    public static void Printmaze(int soln[][]){
        for(int i=0;i<soln.length;i++){
            for(int j=0;j<soln[0].length;j++){
                 System.out.print(soln[i][j]+" ");
            }
            System.out.println();
        }
    }


    public static boolean isSafe(int maze[][],int row,int col){
        if(row >= 0 && row < maze.length &&
        col >= 0 && col < maze[0].length &&
        maze[row][col] == 1){
            return true;
        }
        return false;
    }
    public static boolean SolveRatmaze(int maze[][],int row,int col,int soln[][]){
        
        //base case
        if(row==maze.length-1 && col==maze.length-1 && maze[row][col]==1){
            soln[row][col]=1;
            return true;
            
        }
        //recursion
        if(isSafe(maze,row,col)){
            //if already visited
            if(soln[row][col]==1){
                return false;
            }
            //if not then
            soln[row][col]=1;

            //for right
            if(SolveRatmaze(maze,row,col+1,soln)){
                return true;
            }
            //for left
            if(SolveRatmaze(maze,row,col-1,soln)){
                return true;

            }
            //for up
            if(SolveRatmaze(maze,row-1,col,soln)){
                return true;
            }
            //for down
            if(SolveRatmaze(maze,row+1,col,soln)){
                return true;
            }
            soln[row][col]=0;//backtrack
        }
        
        return false;

    }
    public static void main(String args[]){
        
        int maze[][]={{1,0,0,0},
                      {1,1,0,1},
                      {0,1,0,0},
                      {1,1,1,1}};

            int N=maze.length;
            int soln[][]=new int[N][N];          

         if(SolveRatmaze(maze, 0, 0,soln)){
            Printmaze(soln);
         }else{
            System.out.println("Solution does not exist");
         }





    }
}
