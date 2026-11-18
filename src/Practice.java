class Practice{
    public static int minSum(int[] arr,int target){
        int left = 0;
        int sum  = 0;
        int minLenght = Integer.MAX_VALUE;
        for (int right=0;right<arr.length;right++){
            sum += arr[right];

            while(sum>=target){
                int currentLength = right-left+1;
                 minLenght = Math.min(minLenght,currentLength);
                 sum -= arr[left];
                 left++;
            }
        }
        return minLenght==Integer.MAX_VALUE?0:minLenght;
    }
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int target = 7;
        System.out.println(minSum(arr,target));
    }
}