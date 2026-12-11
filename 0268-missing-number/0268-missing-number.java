class Solution {
    public int missingNumber(int[] nums) {
        int arraySum = 0;
        int lengthSum = 0;

        for(int num : nums){
            arraySum += num;
        }

        for(int i=1; i<=nums.length; i++){
            lengthSum += i;
        }

        return lengthSum - arraySum;
    }
}