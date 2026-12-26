class Solution {
    public long minimumSteps(String s) {
        long blackCount = 0;
        long swap = 0;
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == '1'){
                blackCount++;
            }else{
                swap += blackCount;
            }
        }
        return swap;

    }
}