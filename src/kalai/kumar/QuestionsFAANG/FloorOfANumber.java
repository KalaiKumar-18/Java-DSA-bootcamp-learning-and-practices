package kalai.kumar.QuestionsFAANG;

// Q. Find the floor of a number in the array. same as ceiling question only change is there we
// return 16 answer for 15 tar, here we are going to return 14 answer for the target number 15
// Greatest number less than or equal to target number

public class FloorOfANumber {
    public static void main(String[] args) {
        int[] a = {2,3,5,9,12,14,16,18};
        int tar = 15;
        int ans = fun(a,tar);
        System.out.println(ans);
    }
    static int fun(int[] a, int tar){


        if(tar < a[0]){  // this condition is the other change between ceiling and floor
            return -1;     // in this problem if we give tar = 1/0/-1/-2... it will give error of out of bound
                           // i.e. end index will become -1 and there is no -1 index in the array so out of bound error
        }                    // but if we give tar = >18 like 100 it will give ans as 18


        int start = 0;
        int end = a.length - 1;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if (a[mid] < tar) {
                start = mid + 1;
            } else if (a[mid] > tar) {     //always write tar first and condition </> then the value, good practice
                end = mid - 1;
            }else{
                return a[mid];
            }
        }
        return a[end];
    }
}
