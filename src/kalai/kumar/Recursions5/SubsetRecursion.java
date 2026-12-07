package kalai.kumar.Recursions5;

/*
   Subsets are used when there is permutations and combinations
   subsets = non-adjacent collections like {3,4,5} = {3}, {3,5}, {3,4}, {3,4,5}, {4,5}, {4}, {5}

   the pattern of taking some elements and removing some is known as subset pattern
 */

import java.util.ArrayList;

public class SubsetRecursion {
    public static void main(String[] args) {
        //sub("","abc");
        //System.out.println(subseq("", "abc"));
        //subascii("", "abc");
        System.out.println(subasciiseq("", "abc"));
    }
    static void sub(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        sub(p + ch, up.substring(1));
        sub(p, up.substring(1));
    }

    static ArrayList<String> subseq(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = subseq(p + ch, up.substring(1));
        ArrayList<String> right = subseq(p, up.substring(1));
        left.addAll(right);
        return left;
    }


    static void subascii(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subascii(p + ch, up.substring(1));
        subascii(p, up.substring(1));
        subascii(p + (ch + 0), up.substring(1));
    }

    static ArrayList<String> subasciiseq(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            //list.removeIf(String::isEmpty); // extra from gpt coz I don't know edge case to remove empty string
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> first = subasciiseq(p + ch, up.substring(1));
        ArrayList<String> second = subasciiseq(p, up.substring(1));
        ArrayList<String> third = subasciiseq(p + (ch + 0), up.substring(1));
        first.addAll(second);
        first.addAll(third);
        return first;
    }
}
