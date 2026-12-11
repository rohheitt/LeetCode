class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int expectedSum = n * (n + 1) / 2; //formuls for sum of n numbers!

        for(int num : nums){
            sum += num;
        }

        return expectedSum - sum;
    }
}