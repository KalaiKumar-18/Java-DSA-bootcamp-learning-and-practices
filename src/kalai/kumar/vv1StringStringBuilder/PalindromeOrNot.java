package kalai.kumar.vv1StringStringBuilder;

public class PalindromeOrNot {
    public static void main(String[] args) {
        String str = "adcbas";
        System.out.println(fun(str));
    }
    static boolean fun(String str){
        if(str == null || str.isEmpty()){ //str.length() == 0 also same as str.isEmpty()
            return true;
        }
        str = str.toLowerCase();
        for (int i = 0; i < str.length()/2; i++) {
            char start = str.charAt(i);
            char end = str.charAt(str.length()-1-i);
            if(start!=end){
                return false;
            }
        }
        return true;
    }
}
