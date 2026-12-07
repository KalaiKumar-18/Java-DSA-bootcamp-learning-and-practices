package kalai.kumar.vv3BitWiseNumberSystems;

import java.util.Arrays;

public class tryy {
    public static void main(String[] args) {
                int[] nums = {1, 2, 2, 4};
                int[] ans = findErrorNums(nums);
                System.out.println(Arrays.toString(ans)); // 2 3
            }

            static int[] findErrorNums(int[] nums) {

                int xor = 0;
                int n = nums.length;

                // Step 1: XOR all array elements and numbers from 1 to n
                for (int i = 0; i < n; i++) {
                    xor ^= nums[i];
                    xor ^= (i + 1);
                }

                // xor = duplicate ^ missing

                // Step 2: Get rightmost set bit
                int rightMostSetBit = xor & (-xor);

                int x = 0, y = 0;

                // Step 3: Divide numbers into two groups
                for (int i = 0; i < n; i++) {

                    if ((nums[i] & rightMostSetBit) != 0)
                        x ^= nums[i];
                    else
                        y ^= nums[i];

                    if (((i + 1) & rightMostSetBit) != 0)
                        x ^= (i + 1);
                    else
                        y ^= (i + 1);
                }

                // Step 4: Identify duplicate and missing
                for (int num : nums) {
                    if (num == x)
                        return new int[]{x, y};
                }

                return new int[]{y, x};
            }
}
