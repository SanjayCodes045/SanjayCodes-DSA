class BrowserHistory {

    Deque<String> backHistory;
    Deque<String> forwardHistory;

    public BrowserHistory(String homepage) {
        backHistory = new ArrayDeque<>();
        forwardHistory = new ArrayDeque<>();
        backHistory.push(homepage);
    }
    
    public void visit(String url) {
        backHistory.push(url);
        // while(!forwardHistory.isEmpty()){
        //     forwardHistory.pop();
        // }
        forwardHistory = new ArrayDeque<>();
    }
    
    public String back(int steps) {
        while(steps > 0){
            if(backHistory.size() > 1){
                forwardHistory.push(backHistory.pop());
            }else{
                break;
            }
            steps--;
        }
        return backHistory.peek();
    }
    
    public String forward(int steps) {
        while(steps > 0){
            if(forwardHistory.size() > 0){
                backHistory.push(forwardHistory.pop());
            }else{
                break;
            }
            steps--;
        }
        return backHistory.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */