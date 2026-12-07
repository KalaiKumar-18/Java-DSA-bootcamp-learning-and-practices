package kalai.kumar.Recursions5;

/*
   Q1.Remove a's from the string given
   2 approaches - 1. pass the answer string in the argument - can be passed to the future calls
                  2. create answer variable in the function body - new creation in every calls
   Removing a string from string i.e. like remove apple from string given
 */
public class Strings {
    public static void main(String[] args) {
        skip("", "baccad");
        System.out.println(skipp("baccad"));
        System.out.println(skipapple("bcapplecd"));
        System.out.println(skipappnotapple("bcapplecd"));
    }
    static void skip(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if(ch == 'a'){
            skip(p,up.substring(1));
        }else{
            skip(p+ch, up.substring(1));
        }
    }

    static String skipp(String up){
        if(up.isEmpty()){
            return "";
        }
        char ch = up.charAt(0);
        if(ch == 'a'){
            return skipp(up.substring(1));
        }else{
            return ch + skipp(up.substring(1));
        }
    }

    static String skipapple(String up){
        if(up.isEmpty()) return "";
        if(up.startsWith("apple")) return skipapple(up.substring(5));
        else return up.charAt(0) + skipapple(up.substring(1));
    }

    static String skipappnotapple(String up){
        if(up.isEmpty()) return "";
        if(up.startsWith("app") && !up.startsWith("apple")) return skipappnotapple(up.substring(3));
        else return up.charAt(0) + skipappnotapple(up.substring(1));
    }
}
