class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        // distinct elements pairing 
        int freq = 1, majorityElement = nums[0];
        for(int i = 1; i < n; i++)
        {
           if(nums[i] == majorityElement)
           {
                freq += 1;
           } 
           else
           {
                if(freq < 1)
                {
                    majorityElement = nums[i];
                    freq = 1;
                }
                else
                {
                    // un-paired elements exits, do-pairing for distinct elements
                    freq -= 1;
                }
           }
        }
        return majorityElement;
    }
}
// TC : O(N)
// SC : O(1)
