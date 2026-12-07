package kalai.kumar.QuestionsFAANG;

public class RotationCountOfRotatedArray {
    public static void main(String[] args) {
        int[] a = {15,18,2,3,6,12};
        System.out.println(findk(a));
        System.out.println(findpivot(a));
    }

    static int findk(int[] a){
        int n = findpivot(a);
        int k = n + 1;
        return k;
    }
    // use this if there is no duplicates in the array
    static int findpivot(int[] a){
        int start = 0;
        int end = a.length -1;
        while(start <= end){
            int mid = start + (end - start) / 2;
            if(mid < end && a[mid] > a[mid + 1]){
                return mid;
            }
            if(mid > start && a[mid] < a[mid - 1]){
                return mid - 1;
            }
            if(a[mid] <= a[start]){
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return -1;
    }

    // use this if there is duplicates in the array
    static int findpivotduplicate(int[] a){
        int start = 0;
        int end = a.length - 1;
        while(start <= end){
            int mid = start + (end - start) / 2;
            if(mid < end && a[mid] > a[mid + 1]){
                return mid;
            }
            if(mid > start && a[mid] < a[mid - 1]){
                return mid - 1;
            }
            if(a[start] == a[mid] && a[mid] == a[end]){
                if(a[start] > a[start + 1]){
                    return start;
                }
                start++;
                if(a[end] < a[end - 1]){
                    return end - 1;
                }
                end--;
            }
            else if (a[start] < a[mid] || (a[start] == a[mid] && a[end] < a[mid]) ){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
}


