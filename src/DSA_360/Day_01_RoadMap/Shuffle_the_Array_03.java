import java.util.Arrays;

public class Shuffle_the_Array_03 {
    public static int[] shuffle(int[] nums, int n) {
    int[] res = new int[nums.length];
    int even = 0;
    int odd = 0;
    for(int i = 0;i<nums.length;i++){
        if(i%2==0){
            res[i] = nums[even];
            even++;
        }
        else{
            res[i] = nums[n+odd];
            odd++;
        }
    }
        return res;
    }
    //leetcode solution
    public int[] shuffle_01(int[] nums, int n) {
        int arr[]=new int[2*n];
        for(int i=0;i<n;i++){
            arr[2*i]=nums[i];
            arr[2*i+1]=nums[i+n];
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] nums = {2,5,1,3,4,7};
        System.out.println(Arrays.toString(shuffle(nums,nums.length/2)));
    }
}
