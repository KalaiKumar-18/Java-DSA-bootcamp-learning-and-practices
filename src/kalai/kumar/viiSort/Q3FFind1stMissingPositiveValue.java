package kalai.kumar.viiSort;

// Find the smallest missing positive value of an array
// Here we will use cyclic sort but in question (1,N) is not mentioned
// Asked in Amazon interview

public class Q3FFind1stMissingPositiveValue {
    public static void main(String[] args) {
        int[] arr = {7,8,9,11,12};
        int ans = cycle(arr);
        System.out.println(ans);
    }
    static int cycle(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correct = arr[i] - 1;
            if(arr[i] > 0 && arr[i] != arr[correct] && arr[i] <= arr.length){
                swap(arr, i, correct);
            }else{
                i++;
            }
        }
        for (int j = 0; j < arr.length; j++) {
            if(arr[j] != j+1){
                return j+1;
            }
        }
        return arr.length;
    }
    static void swap(int[] arr, int first , int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
