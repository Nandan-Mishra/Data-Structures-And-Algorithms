class Solution {
    public String longestPalindrome(String s) {
        int n = s.length()-1;
        int start = 0, end = 0;
        for(int i=0;i<n;i++){
            int oddLen = expand(s,i,i);
            int evenLen = expand(s,i,i+1);
            int finalLen= Math.max(oddLen,evenLen);

            if(finalLen >(end - start)){
                start = i - (finalLen-1)/2;
                end = i + (finalLen/2);
            }
        }
        return s.substring(start,end+1);
    }
    public int expand(String s, int left, int right){
        while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
}