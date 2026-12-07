package kalai.kumar.ivArrays;

public class FindMax {
    public static void main(String[] args) {
        // find max value from the array, array get input from user, get range input from user, find max
        int[] arr = {1111,22,333,4,5,6};
//        Scanner in = new Scanner(System.in);
//        int limit = in.nextInt();
//        int r1 = in.nextInt();
//        int r2 = in.nextInt();
//        int[] arr1 = new int[limit];
//        for (int i = 0; i < limit; i++) {
//            arr1[i] = in.nextInt();
//        }
//        System.out.println(Arrays.toString(arr1));
//        System.out.println(maxrange(arr1,limit,r1,r2));
        System.out.println(findmax(arr));

    }
    static int maxrange(int[] arr1, int limit, int r1, int r2){
        if(r1 > r2){
            return -1; // this edge cases
        }
        if(arr1 == null){
            return -1;
        }
        int max = arr1[r1];
        for (int i = r1; i <= r2; i++) {
            if(arr1[i] > max){
                max = arr1[i];
            }
        }
        return max;
    }
    static int findmax(int[] arr){
        if(arr.length == 0){
            return -1;
        }
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
