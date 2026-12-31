class Solution {
    static void findPreviousSmallerIndex(int[] arr, int[] prev){
        Deque<Integer> st = new ArrayDeque<>();
        
        for(int i = 0; i < arr.length; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                prev[i] = -1;
            }else{
                prev[i] = st.peek();
            }
            st.push(i);
        }
    }
    static void findNextSmallerIndex(int[] arr, int[] next){
        Deque<Integer> st = new ArrayDeque<>();
        int n = arr.length;
        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                next[i] = n;
            }else{
                next[i] = st.peek();
            }
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] prev = new int[n];
        int[] next = new int[n];
        
        findPreviousSmallerIndex(heights,prev);
        findNextSmallerIndex(heights, next);
        
        int maxArea = -1;
        
        for(int i = 0; i < n; i++){
            int height = heights[i];
            int width  = next[i] - prev[i] -1;
            int area = height*width;
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] height = new int[cols];

        int maxArea = 0;

        for(int row = 0; row < rows; row++){
            for(int col = 0; col<cols; col++){
                if(matrix[row][col] == '1'){
                    height[col]++;
                }else{
                    height[col] = 0;
                }
            }

            int area = largestRectangleArea(height);
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;

    }
}