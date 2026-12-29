package DSA_360.Day_01_RoadMap;

import java.util.Arrays;

public class Concatenation_of_Array_01 {
    public static int[] getConcatenation(int[] nums) {
        int[] result = new int[nums.length*2];
        System.out.println(result.length);
        for(int i = 0;i<result.length;i++){
            int index = i%nums.length;
            result[i] = nums[index];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,2,1};
        System.out.println(Arrays.toString(getConcatenation(arr)));
    }
    }
//https://leetcode.com/problems/concatenation-of-array/