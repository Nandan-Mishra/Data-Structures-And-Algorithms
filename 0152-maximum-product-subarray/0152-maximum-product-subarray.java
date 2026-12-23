class Solution {
    public int maxProduct(int[] nums) { // This is solve with prefix sum pattern not with kdanes because kdanes skip the negative values so product might get less in this pattern.
        int prefixProd = 1, suffixProd = 1, n = nums.length ;
        int ans = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(prefixProd == 0) prefixProd = 1;
            if(suffixProd == 0) suffixProd = 1;

            prefixProd *=nums[i];
            suffixProd *=nums[n-i-1];

            ans = Math.max (ans, Math.max(prefixProd, suffixProd));
        }
        return ans;
    }
}