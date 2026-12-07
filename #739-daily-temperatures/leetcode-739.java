class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int len = temperatures.length;
        int[] answers = new int[len];

        Stack<Integer> stck = new Stack<>();
        int top;
        
        for (int ind = 0; ind < len; ind ++){
            
            while ( !stck.isEmpty()  && temperatures[ind] > temperatures[stck.peek()] ){
                top = stck.pop();
                answers[top] = ind - top;
            }
            stck.push(ind);
           
        }

        return answers;
    }
}