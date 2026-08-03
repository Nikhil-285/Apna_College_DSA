public class ConvertUpper {
    public static String tooUppercase(String str){
        StringBuilder sb=new StringBuilder("");
        char ch=Character.toUpperCase(str.charAt(0));
        
        sb.append(ch);
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                 i++;
                 sb.append(Character.toUpperCase(str.charAt(i)));

            }else{
                sb.append(str.charAt(i));
            }
        }
        
        return sb.toString();
    }
   public static void main(String args[]){
    String str="hi i am nikhil";
      System.out.println(tooUppercase(str));
     

//Substrings Function
       String str2="Nikhil";
     String s3= str2.substring(0, 3);
      System.out.println(s3);
   }
}
