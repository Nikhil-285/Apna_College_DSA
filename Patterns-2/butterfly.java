public class butterfly {
    //MOST IMPORTANT PATTERN
    public static void Butterfly(int n){
        for(int i=1;i<=n;i++){
            //Print star(i)
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //Print spaces(2(n-i))
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //Star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }

       for(int i=n;i>=1;i--){
         //Print star(i)
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //Print spaces(2(n-i))
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //Star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
       }

    }
    public static void main(String args[]){
        Butterfly(4);
    }
}
