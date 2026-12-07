package kalai.kumar.viBinarySearchIn2DArray;

import java.util.Arrays;

public class SearchInSorted2DArray {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println(Arrays.toString(search(arr,6)));
    }
    static int[] search(int[][] arr, int target){
        int row = arr.length;
        int col = arr[0].length; // cautious this can be empty also, put a check here

        if(row == 1){
            return binarysearch(arr,row,0,col-1,target);
        }

        int rStart = 0;
        int rEnd = row - 1;
        int cMid = col/2;

        // run the loop till two rows are remaining
        while(rEnd < (rEnd - 1)){ // while this is true it will have more than 2 rows
            int mid = rStart + (rEnd - rStart) / 2;
            if(arr[mid][cMid] == target){
                return new int[]{mid,cMid};
            }
            if(arr[mid][cMid] < target){
                rStart = mid;
            }else{
                rEnd = mid;
            }
        }

        // now we have 2 rows remaining
        // check whether the target is in the sol of 2 rows
        if(arr[rStart][cMid] == target){
            return new int[]{rStart, cMid};
        }
        if(arr[rStart + 1][cMid] == target){
            return new int[]{rStart + 1, cMid};
        }

        //search in 1st half
        if(target <= arr[rStart][cMid - 1]){
            return binarysearch(arr,rStart,0,cMid-1,target);
        }
        //search in 2nd half
        if(target >= arr[rStart][cMid + 1] && target <= arr[rStart][col - 1]){
            return binarysearch(arr,rStart,cMid + 1,col - 1,target);
        }
        //search in 3rd half
        if(target <= arr[rStart + 1][cMid - 1]){
            return binarysearch(arr,rStart + 1,0,cMid-1,target);
        }
        //search in 4th half
        else{
            return binarysearch(arr,rStart + 1,cMid + 1,col - 1,target);
        }

    }


    // search in the rows provided and columns provided
    static int[] binarysearch(int[][] arr, int row, int cStart, int cEnd, int target){
        while(cStart <= cEnd){
            int mid = cStart + (cEnd - cStart) / 2;
            if(arr[row][mid] == target){
                return new int[]{row,mid};
            }
            if(arr[row][mid] < target){
                cStart = mid + 1;
            }else{
                cEnd = mid - 1;
            }
        }
        return new int[]{-1,-1};
    }
}
