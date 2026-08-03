public class DuplicateinStr {
    public static void Duplicate(String str,int idx,boolean map[],StringBuilder newstr){
        //Base case
        if(idx==str.length()){
            System.out.print(newstr);
            return;
        }
        //kaam
        char currChar=str.charAt(idx);
        if(map[currChar-'a']==true){
            //it means the char is duplicate
            Duplicate(str, idx+1, map, newstr);
        }else{
            map[currChar-'a']=true;
           
            Duplicate(str, idx+1, map,  newstr.append(currChar));

        }
    }
    public static void main(String args[]){
      boolean map[]=new boolean[26];
      StringBuilder newstr=new StringBuilder("");
      String str="appnnacollege";
      Duplicate(str, 0, map, newstr);
    }
}
