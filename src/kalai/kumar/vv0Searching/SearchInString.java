package kalai.kumar.vv0Searching;

import java.util.Arrays;

public class SearchInString {
    public static void main(String[] args) {
        String a = "kalai";
        char c = 'a';
        boolean ans = fun(a,c);
        System.out.println(ans);
        boolean ans1 = fun1(a,c);
        System.out.println(ans1);

        System.out.println(Arrays.toString(a.toCharArray())); // changes string to char array
    }
    static boolean fun(String a, char c){
        if(a.length()==0){
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if(c == a.charAt(i)){
                return true;
            }
        }
        return false;
    }

    static boolean fun1(String a, char c){
        if(a.length()==0){
            return false;
        }
        // enhanced for loop / for each method
        for(char ch : a.toCharArray()){ // for every character in my a.toCharArray()
            if(ch == c){   // condition
                return true;
            }
        }
        return false;
    }
}
