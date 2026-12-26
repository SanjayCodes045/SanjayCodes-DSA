class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int additions = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                st.push(ch);
            }else{
                if(st.isEmpty()){
                    additions++;
                }else{
                    st.pop();
                }
            }
        }
        return st.size() + additions;
    }
}