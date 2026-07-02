import java.util.*;
public class prac1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        // System.out.print("Enter YOur THree Numbers:");
        // int A=sc.nextInt();
        // int B=sc.nextInt();
        // int C=sc.nextInt();
        // float avg=(float)(A+B+C)/3;
        // System.out.print(avg);


        System.out.print("ENter the cost of items:");
        int A=sc.nextInt();
        int B=sc.nextInt();
        int C=sc.nextInt();
        double bill=A+(A*((float)18/100))+B+(B*((float)18/100))+C+(C*((float)18/100));
        System.out.print("Your total BILL is:"+bill);
    }
}
