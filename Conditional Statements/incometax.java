import java.util.*;
public class incometax {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please Enter your Annual Income:");
        int income=sc.nextInt();
        int tax;

        if(income<500000){
         tax=0;
         System.out.println("NO TAX for you:)");
        }
        else if(income>=500000 && income<1000000){
            tax=(int)(income*(0.20));
              System.out.println("Total Tax:"+tax);
        }
        else{
            tax=(int)(income*(0.30));
            System.out.println("Total Tax:"+tax);
        }
    }
}
