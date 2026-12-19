class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
       HashMap<Integer,Integer> map = new HashMap<>();
       map.put(0,-1);
       int prefixSum = 0, n=nums.length;

       for(int i=0;i<n;i++){
        prefixSum += nums[i];
        int rem = prefixSum%k;

        if(map.containsKey(rem)){
            if(i-map.get(rem)>=2){
                return true;
            }
        }
        else{
            map.put(rem,i);
        }
       }
       return false; 
    }
}