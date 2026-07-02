import java.util.*;
public class prime {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int n=sc.nextInt();
         if(n==2){
                System.out.println("It is a Prime number");
            }
            boolean isprime=true;
        
        for(int i=2;i<=Math.sqrt(n);i++){   //Optimisation in the code 
           
            if(n%i==0){
                
                isprime=false;
                break;

            }
        }
        if(isprime==true){
            System.out.println("Prime number");

        }else{
            System.out.println("Not a Prime Number");
        }
    }
    
}
