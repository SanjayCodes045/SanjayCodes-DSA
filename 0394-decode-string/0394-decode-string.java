class Solution {
    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        StringBuilder curr = new StringBuilder();
        int number = 0;

        for(char ch: s.toCharArray()){
            if(Character.isDigit(ch)){
                number = number * 10 + (ch - '0');
            }else if(ch == '['){
                countStack.push(number);
                stringStack.push(curr);
                number = 0;
                curr = new StringBuilder();
            }else if(ch == ']'){
                int repeatCount = countStack.pop();
                StringBuilder prev = stringStack.pop();
                for(int i = 1; i <= repeatCount; i++){
                    prev.append(curr);
                }
                curr = prev;
            }else{
                curr.append(ch);
            }
        }
        return curr.toString();
    }
}