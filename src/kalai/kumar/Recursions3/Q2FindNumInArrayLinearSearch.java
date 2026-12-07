package kalai.kumar.Recursions3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q2FindNumInArrayLinearSearch {
    public static void main(String[] args) {
//        int[] arr = {1,2,3,5,9,18,45};
//        int target = 5;
//        System.out.println(search(arr,target,0));
//        System.out.println(find(arr,target,0));
//        System.out.println(searchLast(arr,target,arr.length-1));
//        System.out.println(linearsearch(arr,target,0));
//        System.out.println(binarysearch(arr,target));
        int[] arr1 = {1,2,3,4,4,4,5,6,7};
        int tar = 4;
//        findall(arr1, tar, 0);
//        System.out.println(list);

//        ArrayList<Integer> list1 = new ArrayList<>();
//        System.out.println(findall1(arr1, tar, 0, list1));    // or
        System.out.println(findall1(arr1,tar,0,new ArrayList<>()));   // or
//        ArrayList<Integer> ans = findall1(arr1, tar, 0,new ArrayList<>());
//        System.out.println(ans);

        System.out.println(findallindex(arr1,tar,0));

    }
    static int search(int[] arr, int target, int index){
        if(index == arr.length) return -1;
        if(arr[index] == target) return index;
        return search(arr, target, index+1);
    }

    static boolean find(int[] arr, int target, int index){
        if(index == arr.length) return false;
        return arr[index] == target || find(arr,target, index+1);
    }

    static int searchLast(int[] arr, int target, int index){
        if(index == -1) return -1;
        if(arr[index] == target) return index;
        else return searchLast(arr,target,index-1);
    }

    static int linearsearch(int[] arr, int target, int index){
        while(index < arr.length){
            if(arr[index]==target) return index;
            else index++;
        }
        return -1;
    }

    static int binarysearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end - start) / 2;
            if(arr[mid] == target) return mid;
            if(arr[mid] < target) start = mid+1;
            else end = mid-1;
        }
        return -1;
    }

    static ArrayList<Integer> list = new ArrayList<>();
    static void findall(int[] arr1, int tar, int index){
        if(index == arr1.length){
            return;
        }
        if(arr1[index] == tar){
            list.add(index);
        }
        findall(arr1,tar,index+1);
    }

    static ArrayList<Integer> findall1(int[] arr1, int tar, int ind, ArrayList<Integer> list1){ // object
        // in argument so one object only created with n variables depends on the recursions
        if(ind == arr1.length) return list1; // answer is returned and passed through each function calls
        if(arr1[ind] == tar) list1.add(ind);
        return findall1(arr1, tar,ind+1,list1);
    }

    static ArrayList<Integer> findallindex(int[] arr1, int tar, int index){ // list object not as an argument
        ArrayList<Integer> list2 = new ArrayList<>(); // object created newly each time
        if(index == arr1.length) return list2; // returns the respective objects
        if(arr1[index] == tar) list2.add(index); // adding answer index to the respective objects
        ArrayList<Integer> allbelow = findallindex(arr1,tar,index+1); // recursion line
        list2.addAll(allbelow);  // this line runs after all the recursion function called and while returning
        // this line will run and adds the value from the returning function calls to this list coz here the list2
        // object is
        // created n times the recursion runs, and returns the value for that index function only like empty list or
        // the index value if tar == index of that array ex: [3] but we need [3,4,5] so we need to append the results
        // of each recursion calls to the list2 at last, we can do this by adding this line after the recursion
        // call line.
        return list2; // finally returns the answer including all the index in it

        // *****[for more refer notes]*****
    }
}
