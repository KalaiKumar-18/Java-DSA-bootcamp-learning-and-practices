package kalai.kumar.QuestionsFAANG;

// AMAZON GOOGLE interview question
// here the sorted array is rotated like 1,2,3,4 -> 4,1,2,3 -> 3,4,1,2 so it sorted we can use binary search
// we have 4 cases for the solution
// we need to find the largest element i.e. pivot number
// 1. in the array the pivot and pivot +1 element is only in decreasing order i.e. mid > mid +1 - mid+1 is the ans
// 2. reverse of 1st case i.e. mid < mid -1 - mid -1 is the pivot
// 3. start element >= mid element so we can ignore mid to end elements cuz they are smaller elements than
    // the start which is cuz of rotation by changing end = mid-1, also reason we need to find large element
// 4. reverse of 3rd case, so start = mid + 1, we can ignore before elements
// after finding the pivot there are 3 cases in that too
// 1. if target == pivot, pivot is the answer
// 2. if target > start element, search range is start = 0 to end = pivot - 1
// 3. if target < start element, search range is start = pivot + 1 to end = a.length - 1
// we can solve this simply by using recursion method
// this wont work when the array contains duplicate values
// so we use other cases and conditions to avoid not getting pivot
// 1. if start mid and end are equal then skip duplicates
// 2. in case 1 if either start or end is pivot possible so check both - if start > next element of start then
   // do return start or else make start++, if end < end - 1 then return end -1 or else make end--
// 3. by the 1st 2 cases the left side is sorted and pivot not found then pivot must be in left side
// 3. if either start < mid or start = mid and end < mid, then make start = mid + 1
// 4. or else make end = mid - 1      // by this duplicate elements in an array can also be solved \\

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int[] a = {2,2,2,4,5,6,7,0,1,2,2};
        int tar = 2;
        System.out.println(findpivot(a));
        System.out.println(findpivotduplicateelements(a));
        System.out.println(search(a,tar));
    }
    static int search(int[] a, int target){
        int pivot = findpivot(a);

        // if u did not find the pivot means the array is not rotated
        if(pivot == -1){
            // then do normal binary search
            return binarysearch(a,target,0,a.length - 1);
        }

        // if pivot found, we have 2 ascending sorted arrays
        if(a[pivot] == target){
            return pivot;
        }
        if(target >= a[0]){
            return binarysearch(a,target,0,pivot - 1);
        }else{
            return binarysearch(a,target,pivot + 1, a.length - 1);
        }
    }

    // this will not work in duplicate values

    static int findpivot(int[] a){
        int start = 0;
        int end = a.length - 1;
        while(start <= end){
            int mid = start + (end - start) / 2;
            // 4 cases
            if(mid < end && a[mid] > a[mid+1]){
                return mid;
            }
            if(mid > start && a[mid] < a[mid-1]){
                return mid-1;
            }
            if(a[mid] <= a[start]){
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return -1;
    }

    static int binarysearch(int[] a, int tar, int start, int end){
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if (tar > a[mid]) {
                start = mid + 1;
            } else if (tar < a[mid]) {
                end = mid - 1;
            }else{
                return mid;
            }
        }
        return start;
    }


    static int findpivotduplicateelements(int[] a){
        int start = 0;
        int end = a.length - 1;
        while(start <= end){
            int mid = start + (end - start) / 2;
            // 4 cases
            if(mid < end && a[mid] > a[mid+1]){
                return mid;
            }
            if(mid > start && a[mid] < a[mid-1]){
                return mid-1;
            }

            // if elements in mid, start and end are equal then just skip the duplicates
            if(a[mid] == a[start] && a[mid] == a[end]){
                // skip the duplicates
                //NOTE: what if the start or end element is pivot
                // check if start is pivot
                if(a[start] > a[start + 1]){
                    return start;
                }
                start++;
                // check if end is pivot
                if(a[end] < a[end - 1]){
                    return end - 1;
                }
                end--;
            }
            // left side is sorted so pivot must be in right
            else if (a[start] < a[mid] || (a[start] == a[mid] && a[end] < a[mid]) ){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
