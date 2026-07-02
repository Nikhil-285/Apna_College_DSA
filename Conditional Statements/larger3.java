import java.util.*;
public class larger3 {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Please Enter YOur THree Numbers:");
    int A=sc.nextInt();
    int B=sc.nextInt();
    int C=sc.nextInt();
    
    if(A>=B && A>=C){
        System.out.println(A+ "Is the largest Number");

    }
    else if(B>=A && B>=C){
        System.out.println(B+ "Is the largest Number");

    }
    else{
        System.out.println(C+ "Is the largest Number");
    }

    }
}
