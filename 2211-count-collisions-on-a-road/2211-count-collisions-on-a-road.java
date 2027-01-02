class Solution {
    public int countCollisions(String directions) {
        Deque<Character> st = new ArrayDeque<>();
        int count = 0;
        for(char ch : directions.toCharArray()){
            if(ch == 'R'){
                st.push(ch);
            }else if(ch == 'S'){
                while(!st.isEmpty() && st.peek() == 'R'){
                    st.pop();
                    count += 1;
                    
                }
                st.push('S');
                
            }else{
                if(st.isEmpty()){
                    continue;
                }
                if(st.peek() == 'R'){
                    st.pop();
                    count += 2;
                    while(!st.isEmpty() && st.peek() == 'R'){
                        st.pop();
                        count++;
                    }
                    st.push('S');
                }else if(st.peek() == 'S'){
                    st.push('S');
                    count++;
                }
            }


        }
        return count;
    }
}