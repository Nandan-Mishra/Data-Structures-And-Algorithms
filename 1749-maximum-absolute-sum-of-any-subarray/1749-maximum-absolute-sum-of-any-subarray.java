class Solution {
    public int maxAbsoluteSum(int[] nums) { // to understand the solution watch this video :- http://youtube.com/watch?v=9eswigiGTUQ

    return Math.max(
        Math.abs(maxSumSubarray(nums)), 
        Math.abs(minSumSubarray(nums))
        );
    }
    public int maxSumSubarray(int[] nums){
        int maxSum = nums[0], currSum = 0;
        for(int num : nums){
            currSum +=num;
            maxSum = Math.max(maxSum,currSum);

            if(currSum<0){
                currSum = 0;
            }
        }
        return maxSum;
    }

    public int minSumSubarray (int[] nums){
        int minSum = nums[0], currSum = 0;
        for(int num : nums){
            currSum +=num;
            minSum = Math.min(minSum,currSum);

            if(currSum >0){
                currSum = 0;
            }
        }
        return minSum;
    }
}