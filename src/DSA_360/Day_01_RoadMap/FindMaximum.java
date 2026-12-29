package DSA_360.Day_01_RoadMap;

import java.util.Arrays;
import java.util.Scanner;

public class FindMaximum {
    public static int findMaximum(int[] arr){
        int max = arr[0];
        for(int digit :arr){
            if(digit >max){
                max = digit;
            }
        }
        return max ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the Array : ");
        int length = sc.nextInt();
        int[] arr = new int[length];
        for(int i = 0;i<length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
      System.out.println(findMaximum(arr));

    }
}
