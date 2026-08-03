public class ASSIQ2 {
    public static void NumtoWord(int num){
        if(num==0){
           
            return;
        }
    NumtoWord( num/10);
    int d=num%10;
    if(d==0){
       System.out.print("zero");
    }else if(d==1){
        System.out.print("one");
        
    }else if(d==2){
        System.out.print("two");
       

    }else if(d==3){
        System.out.print("three");
        

    }else if(d==4){
        System.out.print("four");
        

    }else if(d==5){
        System.out.print("five");
        

    }else if(d==6){
        System.out.print("six");
       

    }else if(d==7){
        System.out.print("seven");
        

    }else if(d==8){
        System.out.print("eigth");
        

    }else{
        System.out.print("nine");
        

    }
   

    }
    public static void main(String args[]){
        int num=2019;
      NumtoWord( num);
    }
}
