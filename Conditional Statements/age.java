import java.util.*;
public class age{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Age:");
        int Age=sc.nextInt();

        if(Age>=18){
            System.out.println("Adult");
        }
       else if(Age>13 && Age<18){
            System.out.println("Teenager");
        }
      else{
            System.out.println("NOT ADULT");
        }


    }
}