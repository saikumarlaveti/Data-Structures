package DSA_360.Day_01_RoadMap;

public class Build_Array_from_Permutation_02 {
    public int[] buildArray(int[] nums) {
        int[]ans = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            ans[i] = nums[nums[i]];
        }
        return ans;
    }
}
