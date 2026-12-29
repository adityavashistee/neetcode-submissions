class Solution {
    HashSet<String> operations;
    public int evalRPN(String[] tokens) {
        operations = new HashSet<>();
        operations.add("+");
        operations.add("-");
        operations.add("/");
        operations.add("*");
        Integer output;
        Stack<String> nums = new Stack<>();
        for(String s: tokens) {
            if(operations.contains(s)) {
                int operand_2 = Integer.valueOf(nums.pop());
                int operand_1 = Integer.valueOf(nums.pop());
                int result = executeOperation(operand_1, operand_2, s);
                nums.push(Integer.toString(result));
            } else {
                nums.push(s);
            }
        }
        return Integer.valueOf(nums.pop());
    }

    private int executeOperation(int operand_1, int operand_2, String operand_3) {
        if("+".equals(operand_3)) {
            return operand_1 + operand_2;
        } else if ("-".equals(operand_3)) {
            return operand_1 - operand_2;
        } else if ("*".equals(operand_3)) {
            return operand_1 * operand_2;
        } 
        return operand_1/operand_2;
    }


}
