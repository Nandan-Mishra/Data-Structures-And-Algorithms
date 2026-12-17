class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0, prefixSum=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);

        for (int n:nums){
            prefixSum+=n;
            if(map.containsKey(prefixSum-k)){ // prefixSum - k gives exact no of subarrays we can calculate 
                count+=map.get(prefixSum-k);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}