package kalai.kumar.Recursions5;

import java.util.ArrayList;
import java.util.List;

/*
    to handle duplicate elements in the subset question
    if the add and reject value is same to the previous element then add them only with the new elements
    for the above point the duplicates should be adjacent i.e. to be sorted

 */
public class SubsetDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1,2,2};
        List<List<Integer>> ans = iter(arr);
        for(List<Integer> list : ans){
            System.out.println(list);
        }
    }
    static List<List<Integer>> iter(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int s = 0;
        int e = 0;
        for (int i = 0; i < arr.length; i++) {
            s = 0;
            if(i > 0 && arr[i] == arr[i-1]){
                s = e + 1;
            }
            e = outer.size()-1;
            int n = outer.size();
            for (int j = s; j < n; j++) {
                List<Integer> inter = new ArrayList<>(outer.get(j));
                inter.add(arr[i]);
                outer.add(inter);
            }
        }
        return outer;
    }
}
