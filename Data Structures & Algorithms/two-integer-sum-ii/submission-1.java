class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] output = new int[2];
        int i = 0, j = numbers.length-1;
        while(i<j) {
            int sum = numbers[i] + numbers[j];
            // System.out.println(sum);
            if(sum == target) {
                // System.out.println(i + " " + j);
                output[0] = 1+i;
                output[1] = 1+j;
                break;
            } else if( sum > target) {
                j--;
            } else {
                i++;
            }
        }
        return output;
    }
}
