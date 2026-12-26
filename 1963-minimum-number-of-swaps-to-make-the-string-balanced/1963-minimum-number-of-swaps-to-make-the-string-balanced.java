class Solution {
    public int minSwaps(String s) {
        int open = 0;
        int close = 0;
        for(char ch: s.toCharArray()){
            if(ch == ']' && open > 0){
                open--;
            }else{
                if(ch == ']'){
                    close++;
                }else{
                    open++;
                }
            }
            
        }
        close++;
        return close / 2;
    }
}