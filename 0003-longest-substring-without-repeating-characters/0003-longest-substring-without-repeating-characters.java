class Solution { // Sliding window O(n) Approach 
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int left = 0, maxLen = 0, n = s.length();

        for(int right=0;right<n;right++){
            char ch = s.charAt(right);

            if(map.containsKey(ch)){
                left = Math.max(left,map.get(ch)+1);
            }
            map.put(ch,right);
            maxLen = Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}

/*class Solution { //Sliding window 2(n) approach 
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int left = 0, maxLen = 0, n = s.length();

        for(int right=0;right<n;right++){
            char ch = s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);

            while(map.get(ch)>1){
                char leftChar = s.charAt(left);
                map.put(leftChar,map.get(leftChar)-1);
                left++;
            }
            maxLen = Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}*/