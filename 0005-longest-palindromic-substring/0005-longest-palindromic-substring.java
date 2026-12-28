class Solution {
    static int palindrom(String s, int left, int right){
        int max = 0;
        while(left >= 0 && right < s.length() && s.charAt(left)  == s.charAt(right)){
            left--;
            right++;


        }
        return right - left - 1;
    }
    public String longestPalindrome(String s) {
        int initial = 0;
        int maxLen = 0;
        for(int i = 0; i < s.length(); i++){
            int odd = palindrom(s, i, i);
            int even = palindrom(s, i, i+1);

            int max  = Math.max(odd,even);
            if(max > maxLen){
                maxLen = max;
                initial = i -(maxLen- 1)/2;
            }
        }
        return s.substring(initial, maxLen+initial);
    }
}