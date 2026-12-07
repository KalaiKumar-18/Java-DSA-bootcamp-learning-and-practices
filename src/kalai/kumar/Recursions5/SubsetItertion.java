package kalai.kumar.Recursions5;

import java.util.ArrayList;
import java.util.List;

/*
    in iteration method we are going from empty array to final answer step by step
    ex: {1,2,3} add and reject 1 to the ans then add and reject 2 to the previous ans i.e. [],[1] then we will get
    [],[1],[2],[1,2] then add and reject 3 - [],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3] is the final answer
    in this we are adding the new elements to the previous answer array so keep an external original array and just
    add new elements to it
 */
public class SubsetItertion {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        List<List<Integer>> ans = iter(arr);
        for(List<Integer> list : ans){
            System.out.println(list);
        }
    }
    static List<List<Integer>> iter(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                List<Integer> inter = new ArrayList<>(outer.get(i));
                inter.add(num);
                outer.add(inter);
            }
        }
        return outer;
    }
}


/*
      Time Complexity - 0(n * 2^n) the number of subsets is 2^n
      Space Complexity - 0(2^n * n) total no.of subsets * space taken by each subset i.e. 0(n) so n
 */