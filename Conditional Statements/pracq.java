import java.util.*;
public class pracq {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    // System.out.println("Enter a number:");
    // int num=sc.nextInt();
    // if(num>0){
    //     System.out.println("It is a Positive Number");
    // }
    // else if(num<0){
    //     System.out.println("It is a negative Number");
    // }
    // else{
    //     System.out.println("Invalid Input");
    // }
  

    //Days of week
    System.out.println("Enter any number day:");
    int day=sc.nextInt();
    int div;
    div=day%7;
    switch (div) {
        case 1:
            System.out.println("Sunday");
            break;
        case 2:
            System.out.println("Monday") ;
            break;  
        case 3:
            System.out.println("Tuesday") ;
            break; 
        case 4:
            System.out.println("Wednesday") ;
            break; 
        case 5:
            System.out.println("THursday") ;
            break; 
        case 6:
            System.out.println("Friday") ;
            break; 
        case 7:
            System.out.println("Saturday") ;
            break;                      
    
        default:
            System.out.println("Invalid input");
            
    }
    


     }
    }
