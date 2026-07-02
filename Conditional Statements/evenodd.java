import java.util.*;
public class evenodd {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any Number:");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("Number is EVEN");
        }
        else{
            System.out.println("NUmber is ODD");
        }
    }
}
