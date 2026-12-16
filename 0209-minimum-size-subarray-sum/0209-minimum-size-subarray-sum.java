class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0, left = 0, minLength = Integer.MAX_VALUE, n = nums.length;

        for(int right=0;right<n;right++){
            sum+=nums[right];
            while(sum>=target){
                minLength = Math.min(minLength,right-left+1);
                sum-=nums[left];
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0:minLength;
    }
}