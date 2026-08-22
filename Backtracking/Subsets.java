public class Subsets {
    public static void FindSubset(String str,String ans,int i){
       //Base Case
        if(i==str.length()){
            if(ans.length()==0){
                System.err.println("null");
            }else{
                System.err.println(ans);
            }
            return;
        }
       //kaam(Resurion)
       //As every letter will  have two choices 1)YEs 2)No

       //1)Yes wala case
       FindSubset(str, ans+str.charAt(i), i+1);
       //2)No wala case
       FindSubset(str, ans, i+1);
    }
    public static void main(String args[]){
        String str="abc";
        FindSubset(str, "", 0);
    }
}
