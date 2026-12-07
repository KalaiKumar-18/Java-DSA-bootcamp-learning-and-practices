package kalai.kumar.vv5Bactracking;

import java.util.ArrayList;
import java.util.List;

public class Q6FindAllPalindromicPartitionsOfaString {
    public static void main(String[] args) {
        String str = "geeks";
        List<List<String>> res = new ArrayList<>();
        System.out.println(print(res,str));
    }
    static List<List<String>> print(List<List<String>> res,String str){
        List<List<String>> list = new ArrayList<>();
        check(0,str, new ArrayList<>(),list);
        return list;
    }
    static void check(int start, String str, List<String> path, List<List<String>> res){
        if(start == str.length()){
            res.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < str.length(); end++) {
            if(ispalin(str,start,end)){
                path.add(str.substring(start,end+1));
                check(end+1, str, path, res);
                path.remove(path.size()-1);
            }
        }
    }

    static boolean ispalin(String bb, int i, int j) {
        while(i<j){
            if(bb.charAt(i) != bb.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
