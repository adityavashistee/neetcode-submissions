class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Map.Entry<Integer, Integer>> stack = new Stack<>();
        int[] output = new int[temperatures.length];

        for(int i = 0; i<temperatures.length; i++) {
            while(!stack.isEmpty() && temperatures[i]> stack.peek().getKey()) {
                Map.Entry<Integer, Integer> entry = stack.pop(); 
                output[entry.getValue()] = i-entry.getValue();
            }
            stack.push(Map.entry(temperatures[i], i));
        }
        return output;
    }
}
