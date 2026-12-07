package kalai.kumar.vv4MathForDSA;

import java.util.ArrayList;
import java.util.List;

public class Q3FactorsButeForce {
    public static void main(String[] args) {
        Brute(4);
        Optimal(20);
        SortedOptimal(20);
    }
    /*
       Factors using brute force method
       Gives 0(log n) time complexity
     */
    static void Brute(int n){
        for (int i = 1; i <= n; i++) {
            if(n%i == 0){
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    /*
       done using sqrt logic i.e. 20's factors are 1,2,4,5,10,20.
       here 1*20 and 20*1 is same, 2*10 and 10*2 is also same and same for 4 and 5
       so we can run loop until sqrt of n
       here the time complexity is 0(sqrt(n))
       note:- here we have to get two answers i.e. i and n/i -> ex:- 2*10 = 20 and 20/2 = 10 = 10*2 = 20, hence
       getting two answers in one loop run
       Also here check for duplicates like 36-> 6*6 is 36 so 6 will be printed twice so have a check condition i.e.
       if n/i is also = to i then just print i not n/i

       here the output is not sorted so space complexity is not optimal
     */
    static void Optimal(int n){
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if(n%i == 0){
                if(n/i == i){
                    System.out.print(i + " ");
                }else{
                    System.out.print(i + " " + n/i + " ");
                }
            }
        }
        System.out.println();
    }

    /*
       Here both the time and space complexity is 0(sqrt(n))
       We just add the n/i answers in a list and printing them in a reverse order using a for loop
       coz the numbers stored in descending order in the list
       Hence we will get the sorted optimal answer
     */
    static void SortedOptimal(int n){
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if(n%i == 0){
                if(n/i == i){
                    System.out.print(i + " ");
                }else{
                    System.out.print(i + " ");
                    res.add(n/i);
                }
            }
        }
        for (int i = res.size() - 1; i >= 0; i--) {
            System.out.print(res.get(i) + " ");
        }
    }
}
