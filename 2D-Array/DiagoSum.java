public class DiagoSum {
    public static int Diagonal(int matrix[][]){
       
       //Normal brute force apporach time complexity (n^2)
        int sum=0;
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(i==j){
        //             sum+=matrix[i][j];
        //         }else if(i+j==matrix.length-1){
        //             sum+=matrix[i][j];
        //         }
        //     }
        // }
        // return sum;


        //Optimum Approach
    for(int i=0;i<matrix.length;i++){

        //for primary diagonal
        sum+=matrix[i][i];
        //for secondary disgonal
        if(i!=matrix.length-1-i){
            sum+=matrix[i][matrix.length-1-i];
        }
    }
    return sum;
    }
    public static void main(String args[]){
        int matrix[][]={{1,2,3,4},
                         {5,6,7,8},
                        {9,10,11,12},
                    {13,14,15,16}};

                    System.out.println("Sum of Diagonal elements is:"+Diagonal(matrix));
    }

}
