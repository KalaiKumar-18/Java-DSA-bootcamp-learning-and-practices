package kalai.kumar.vv5Bactracking;

public class Q4RemoveDuplicatesInAString {
    public static void main(String[] args) {
       String str = "aaabbbcccdddeefg";
       char[] ch = str.toCharArray();
       check(ch,0,"");
        System.out.println(remove(str));
        System.out.println(print(str));
    }
    // recursion approach T-O(n^2) S-O(n)
    static void check(char[] ch, int n, String c){
        if(n == ch.length-1){
            System.out.println(c+ch[n]);
            return;
        }
        if(ch[n] == ch[n+1]){
            check(ch,n+1,c);
        }else{
            check(ch,n+1,c+ch[n]);
        }
    }

    // recursion approach T-O(n^2) S-O(n)
    static String remove(String str){
        if(str.length() <= 1) return str;
        if(str.charAt(0) == str.charAt(1)) return remove(str.substring(1));
        return str.charAt(0) + remove(str.substring(1));
    }


    //linear traversal approach T-O(n) S-O(n)
    static String print(String str){
        int n = str.length();
        StringBuilder s = new StringBuilder();
        if(n == 0) return s.toString();
        for (int i = 0; i < n-1; i++) {
            if(str.charAt(i) != str.charAt(i+1)){
                s.append(str.charAt(i));
            }
        }
        s.append(str.charAt(n-1));
        return s.toString();
    }
}
