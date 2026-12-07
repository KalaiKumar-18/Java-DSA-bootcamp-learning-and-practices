package kalai.kumar.vv5Bactracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q7PowerSetInLexicographicOrder {
    public static void main(String[] args) {
        String str = "abc";
        lexi("",str);   // not in lexicographic order
        System.out.println(lexico(str)); // in lexicographic order
    }
    static void lexi(String p, String str){
        if(str.isEmpty()){
            if(!p.isEmpty()){
                System.out.print(p+" ");
            }
            return;
        }
        char ch = str.charAt(0);
        lexi(p+ch, str.substring(1));
        lexi(p,str.substring(1));
    }

    static List<String> lexico(String str){
        char[] ch = str.toCharArray();
        Arrays.sort(ch);
        List<String> res = new ArrayList<>();
        generate(0,ch,res,new StringBuilder());
//        for(String subset : res){
//            System.out.println(subset);
//        }
        return res;
    }
    static void generate(int index, char[] ch, List<String> res, StringBuilder curr){
        res.add(curr.toString());
        for (int i = index; i < ch.length; i++) {
            curr.append(ch[i]);
            generate(i+1,ch,res,curr);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}
