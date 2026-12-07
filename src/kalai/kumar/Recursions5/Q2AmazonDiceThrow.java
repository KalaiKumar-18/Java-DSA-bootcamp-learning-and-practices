package kalai.kumar.Recursions5;


// Amazon interview question


import java.sql.SQLOutput;
import java.util.ArrayList;

public class Q2AmazonDiceThrow {
    public static void main(String[] args) {
        dice("", 4);
        System.out.println(diceRet("", 4));
        diceface("", 4, 6);
        System.out.println(dicefaceRet("", 4, 6));
    }
    static void dice(String p, int target){
        if(target == 0){
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= 6 && i <= target; i++) {
            dice(p + i, target - i);
        }
    }

    static ArrayList<String> diceRet(String p, int target){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target; i++) {
            ans.addAll(diceRet(p + i, target - i));
        }
        return ans;
    }


    static void diceface(String p, int target, int face){
        if(target == 0){
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= face && i <= target; i++) {
            diceface(p + i, target - i, face);
        }
    }


    static ArrayList<String> dicefaceRet(String p, int target, int face){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 1; i <= face && i <= target; i++) {
            ans.addAll(dicefaceRet(p + i, target - i, face));
        }
        return ans;
    }


}
