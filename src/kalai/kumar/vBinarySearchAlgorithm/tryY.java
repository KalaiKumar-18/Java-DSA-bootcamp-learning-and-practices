package kalai.kumar.vBinarySearchAlgorithm;

import java.util.Arrays;

public class tryY {
    public static void main(String[] args) {
        int[] a = {1,4,8,13};
        int k = 5;
        int aa = maxFrequency(a,k);
        System.out.println(aa);
    }
    static int maxFrequency(int[] nums, int k) {
            Arrays.sort(nums);
            int left = 0;
            long cs = 0;
            int max = 0;

            for(int right = 0; right < nums.length; right++){
                cs += nums[right];
                while((long)nums[right] * (right - left + 1) > cs + k){
                    cs -= nums[left];
                    left++;
                }
                max = Math.max(max, right - left + 1);
            }
            return max;
    }
}

