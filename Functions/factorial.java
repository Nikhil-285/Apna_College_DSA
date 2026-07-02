public class factorial {

public static int Factorial(int n){
    int f=1;
    for(int i=1;i<=n;i++){
        f=f*i;
    }
    return f;
}

public static int BinoCoff(int n,int r){
    int fact_n=Factorial(n);
    int fact_r=Factorial(r);
    int fact_nmr=Factorial(n-r);    //Use of other function as a help (Helper function)

    int binocff=fact_n/(fact_r*fact_nmr);
    return binocff;
}

    public static void main(String args[]){

       System.out.println(BinoCoff(5, 2));

    }
}
