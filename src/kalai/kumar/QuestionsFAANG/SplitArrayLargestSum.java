package kalai.kumar.QuestionsFAANG;

public class SplitArrayLargestSum {
    public static void main(String[] args) {
        int[] a = {7,2,5,10,8};
        int m = 2;
        System.out.println(splitarray(a,m));
    }
    static int splitarray(int[] a, int m){
        int start = 0;
        int end = 0;
        // finding the max ans and min ans and using them as start and end points in a binary search
        for (int i = 0; i < a.length; i++) {
            start = Math.max(start, a[i]); // max value of the array // each value as 1 sub array is max split and the max value in that subarrays is max value of the array
            end = end + a[i]; // total array sum is min times we can split the array into subarray
        }

        // using BS bet the max value and total sum of the array // ans lies bet them
        while(start < end){
            int mid = start + (end - start) / 2;
            int sum = 0;
            int pieces = 1; // min times we can split as per question
            for(int num : a){  // loop of every num in the array a
                if(sum + num > mid){ // if true we cant add more values in the sub array
                    sum = num; // so create new sub array in this line
                    pieces++; // for each add of a value split also increases thats why pieces++
                }else{
                    sum = sum + num; // adding values to the subarray until it exceeds the mid
                }
            }
            if(pieces > m){ // if pieces i.e. split exceeds m(max times we can split as per Q)
                start = mid + 1; // we need to increase the mid value by making start+1 of previous mid to reduce splits by 1
            }else{
                end = mid; // not exceeds so we can make mid smaller to add more splits
            }
        }
        return end; // end == start both are answers
    }
}
