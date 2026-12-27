package DSA_360.Day_03_Space_Complexity;

import java.util.Arrays;

public class ReverseArray {
    public static int[] reverseArray(int[] arr){
        int left = 0;
        int right = arr.length-1;

        while(left < right){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};
        System.out.println(Arrays.toString(reverseArray(arr)));
    }
}
