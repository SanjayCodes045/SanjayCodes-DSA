class Solution {
    public int longestValidParentheses(String s) {
        int open = 0;
        int close = 0;
        int maxLen = 0;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('){
                open++;
            }else{
                close++;
            }
            if(close > open){
                open = 0;
                close = 0;
            }else if(open == close){
                maxLen = Math.max(maxLen, close*2);
            }
        }

        open = 0;
        close = 0;
        for(int i = s.length()-1; i >= 0; i--){
            char ch = s.charAt(i);
            if(ch == '('){
                open++;
            }else{
                close++;
            }
            if(close < open){
                open = 0;
                close = 0;
            }else if(open == close){
                maxLen = Math.max(maxLen, open*2);
            }
        }
        return maxLen;





        // Deque<Integer> st = new ArrayDeque<>();
        // st.push(-1);
        
        // int maxLen = 0;
        // for(int i = 0; i < s.length(); i++){
        //     char ch = s.charAt(i);
        //     if(ch == '('){
        //         st.push(i);
                
        //     }else{
        //         st.pop();
                
        //         if(st.isEmpty()){
        //             st.push(i);
                    
        //         }else{
        //             int currLen = i - st.peek();
        //             maxLen = Math.max(maxLen, currLen);
        //         }
        //     }
        // }
        // return maxLen;
    }
}