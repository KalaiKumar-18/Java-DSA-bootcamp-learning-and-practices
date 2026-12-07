package kalai.kumar.Recursions5;

import java.sql.Array;
import java.util.ArrayList;


//  Google Interview Question


public class Q1GooglePhonePad {
    public static void main(String[] args) {
        //pad("","12");
        ArrayList<String> list = padd("", "12");
        System.out.println(list);

        System.out.println(padd("", "12"));
        System.out.println(padd("", "12").size());

        System.out.println(padCont("","12"));
    }
    static void pad(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digit = up.charAt(0) - '0';
        for (int i = (digit-1)*3; i < digit * 3; i++) {
            char ch = (char) ('a' + i);
            pad(p + ch, up.substring(1));
        }
    }

    static ArrayList<String> padd(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
         }
        ArrayList<String> ans = new ArrayList<>();
        int digit = up.charAt(0) - '0';
        for (int i = (digit-1)*3; i < digit*3; i++) {
            char ch = (char) ('a' + i);
            ans.addAll(padd(p+ch, up.substring(1)));
        }
        return ans;
    }

    static int padCont(String p, String up){
        if(up.isEmpty()){
            return 1;
        }
        int count = 0;
        int digit = up.charAt(0) - '0';
        for (int i = (digit-1)*3; i < digit * 3; i++) {
            char ch = (char) ('a' + i);
            count += padCont(p + ch, up.substring(1));
        }
        return count;
    }
 }
