public class Compress {
    public static String compress(String str){
        // String str2=" ";
        // for(int i=0;i<str.length();i++){
        //     Integer count=1;
        //     while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
        //         count++;
        //         i++;
        //     }
        //     str2+=str.charAt(i);
        //     if(count>1){
        //         str2+=count.toString();
        //     }

        // }
        // return str2;

        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<str.length();i++){
            Integer count=1;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count>1){
                sb.append(count);
            }
        }
       return sb.toString();
       
    }
    public static void main(String args[]){
        String str="aaabbbbcc";
        System.out.print(compress(str));
    }
}
