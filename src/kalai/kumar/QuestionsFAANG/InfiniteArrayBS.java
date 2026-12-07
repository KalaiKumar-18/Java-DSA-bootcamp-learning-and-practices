package kalai.kumar.QuestionsFAANG;

// here if the array is infinite we cant use  the start and snd value to find the target number so we need
// to find the start and end index of the target no. os we are using reverse of log N approach there we used
// to divide the array and finding the answer, here we will increase the box size of start and end
// exponentially so this is also the log N approach
// after finding the chunk or box where the target number lies then after that we will use binary search to
// find the value and it's index in the array
// this is an AMAZON interview question

public class InfiniteArrayBS {
    public static void main(String[] args) {
        int[] a = {3,5,7,9,10,90,100,130,140,160,170};
        int tar = 10;
//        int anss = ans(a,tar);
//        System.out.println(anss);
        System.out.println(ans(a,tar)); // shorter of above 2 lines for output
    }
    static int ans(int[] a, int tar){
        // first we need to find the range
        // first start with a box of size 2
        int start = 0;
        int end = 1;
// condition to increase the size of the box exponentially i.e. if tar > end then increase else run binary search
        if(tar > a[end]){
            int newstart = end + 1; // new start value will next index of previous end
            // double the box value
            // end = previous end + size of the box * 2
            end = end + (end - start +1) * 2;
            start = newstart; // start value cant be updated before the end formula so we use newstart as temp value
        }
        return fun(a,tar,start,end);
    }
    static int fun(int[] a, int tar,int start, int end){
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if (a[mid] < tar) {
                start = mid + 1;
            } else if (a[mid] > tar) {
                end = mid - 1;
            }else{
                // ans found
                return mid;
            }
        }
        return -1;
    }
}
