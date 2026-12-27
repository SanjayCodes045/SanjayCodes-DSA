class Solution {
    public String simplifyPath(String path) {
        Deque<String> st = new ArrayDeque<>();

        String[] parts = path.split("/");
        for(String part : parts){
            if(part.isEmpty() || part.equals(".") || (part.equals("..") && st.isEmpty())){
                continue;
            }
            else if(part.equals("..") && !st.isEmpty()){
                st.pop();
            }else{
                st.push(part);
            }
        }

        if(st.isEmpty()){
            return "/";
        }else{
            StringBuilder str = new StringBuilder();

            while(!st.isEmpty()){
                str.append("/");
                str.append(st.removeLast());
            }
            return str.toString();
        }
    }
}