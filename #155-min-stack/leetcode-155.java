class MinStack {

    int min;
    int[] top_value = new int[2];
    Stack<int[]> stck = new Stack<>();

    public MinStack() {
        this.min = Integer.MAX_VALUE;
    }
    
    public void push(int value) {
        if (value < min)
            min = value;
        stck.push (new int[] {value, min});
    }
    
    public void pop() {
        stck.pop();
        if (!stck.isEmpty()){
            int[] tmp = stck.peek();
            min = tmp[1];
        }
        else
            min = Integer.MAX_VALUE;
    }
    
    public int top() {
        top_value = stck.peek();
        return top_value[0];
    }
    
    public int getMin() {
        top_value = stck.peek();
        return top_value[1];
    }
}
