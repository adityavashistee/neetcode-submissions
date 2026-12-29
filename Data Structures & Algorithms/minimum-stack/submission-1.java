class MinStack {

    Stack<Map.Entry<Integer, Integer>> stack;
    int min;

    public MinStack() {
        stack = new Stack<>();
        min = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        if(val<min) {
            stack.push(Map.entry(val, val));
            min = val;
        } else {
            stack.push(Map.entry(val, min));
        }
        
    }
    
    public void pop() {
        Map.Entry<Integer, Integer> entry = stack.pop();

        if(stack.isEmpty()) {
            min = Integer.MAX_VALUE;
        } else if (min == entry.getValue()) {
            min = stack.peek().getValue();
        }
    }
    
    public int top() {
        return stack.peek().getKey();
    }
    
    public int getMin() {
        return stack.peek().getValue();
    }
}
