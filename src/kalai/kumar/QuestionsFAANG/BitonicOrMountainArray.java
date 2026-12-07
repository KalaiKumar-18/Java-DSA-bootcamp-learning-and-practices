package kalai.kumar.QuestionsFAANG;

// here the array will be like mountains i.e. increasing decreasing order like a[] = {1 2 3 4 2 1 0 1 3 6 9 7 5 2}
// here we can use binary search bcoz the array is sorted and there is no repetitive numbers
// but the difference from normal BS is we don't know the target number rather we should return the max
// number i.e. peak of the mountain value
// so we can use a condition like whether the mid is > or < mid + 1 value if mid is > then end = mid,
// if mid is smaller then start = mid +1, here we add 1 for start bcoz we should find the max no. so if we
// know mid + 1 greater then there is no use for previous start
// then finally we should find when the loop will break - if we dry run an example we will get the ans pointed
// by both the start and end points/variables

public class BitonicOrMountainArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,1};
        System.out.println(fun(a));
    }
    static int fun(int[] a){
        int start = 0;
        int end = a.length -1;
        while(start < end ){
            int mid = start + (end - start) / 2;
            if(a[mid] > a[mid + 1]){
                // u r in dec part of array
                // this may be the ans, but look at left
                // this is why end != mid - 1
                end = mid;
            }else{
                // u r in inc part of array
                // mid + 1 is > so no need of mid
                start = mid + 1;
            }
        }
        // at last start and end are equal pointing towards the largest no. cuz of the above 2 checks
        // start and end are always trying to find the max value in above 2 checks
        //hence, when both r pointing to 1 element that will be the max value in the array that's
        // what the above 2 checks says or ensures
        return a[start];
    }
}

// same solution without any changes for the find the peak element question in leetcode which is medium tough \\