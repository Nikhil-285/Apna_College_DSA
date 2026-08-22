public class Permutation {
    public static void AllPermutations(String str,String ans){
        //Base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //Kaam
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            //"abcd"=>"ab"+d(if we want to delete "c")
            String Newstr=str.substring(0, i)+str.substring(i+1);
            AllPermutations(Newstr, ans+curr);
        }
    }
     public static void main(String args[]){
        String str="abc";
        AllPermutations(str, "");
        
    }
}
