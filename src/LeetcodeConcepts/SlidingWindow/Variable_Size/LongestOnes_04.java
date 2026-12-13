package LeetcodeConcepts.SlidingWindow.Variable_Size;

public class LongestOnes_04 {
    public static int longestOnes(int[] nums, int k) {
      int left = 0;
      int longestWindow = 0;
      int zeroCount = 0;
      for(int right = 0;right<nums.length;right++){
          int num = nums[right];
          if(num ==0){
              zeroCount++;
          }
          while(zeroCount > k){
              if(nums[left] == 0){
                  zeroCount--;
              }
              left++;
          }
          int currentWindow = right-left+1;
          longestWindow = Math.max(currentWindow,longestWindow);
      }
      return longestWindow;
    }
    public static void main(String[] args) {
        int[] nums = {0,0,1,1,0,1,1,1,0};
        System.out.println(longestOnes(nums,2));

    }
}
