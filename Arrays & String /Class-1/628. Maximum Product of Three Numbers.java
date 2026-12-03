class Solution {
    public int maximumProduct(int[] nums) {
        int maxValue = nums[0];
        int secondMaxValue = Integer.MIN_VALUE;
        int thirdMaxValue = Integer.MIN_VALUE;
        int minValue = nums[0];
        int secondMinValue = Integer.MAX_VALUE;
        for(int i = 1; i < nums.length; i++)
        {
            // To find three greatest values 
            if(nums[i] > maxValue)
            {
                thirdMaxValue = secondMaxValue;
                secondMaxValue = maxValue;
                maxValue = nums[i];
            }
            else if(nums[i] > secondMaxValue)
            {
                thirdMaxValue = secondMaxValue;
                secondMaxValue = nums[i];
            }
            else if(nums[i] > thirdMaxValue)
            {
                thirdMaxValue = nums[i];
            }
            // To find two smallest values
            if(nums[i] < minValue)
            {
                secondMinValue = minValue;
                minValue = nums[i];
            }
            else if(nums[i] < secondMinValue)
            {
                secondMinValue = nums[i];
            }
        }
        return Math.max(maxValue * secondMaxValue * thirdMaxValue, minValue * secondMinValue * maxValue);
    }
}
// TC : O(N)
// SC : O(1)
