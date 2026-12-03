class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // At max we can have 2-majority elements 
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        int value1 = nums[0], freq1 = 1, value2 = nums[0], freq2 = 0;
        for(int i = 1; i < n; i++)
        {
            if(nums[i] == value1)
            freq1 += 1;
            else if(nums[i] == value2)
            freq2 += 1;
            else
            {
                // check for distinct elements triplet
                if(freq1 != 0 && freq2 != 0)
                {
                    freq1 -= 1;
                    freq2 -= 1;
                }
                else if(freq1 == 0) // two-unpaired elements not present
                {
                    value1 = nums[i];
                    freq1 = 1;
                }
                else
                {
                    value2 = nums[i];
                    freq2 = 1;
                }
            }
        }
        // check for majority condition 
        freq1 = 0; freq2 = 0;
        for(int i = 0; i < n; i++)
        {
            if(nums[i] == value1)
            freq1 += 1;
            else if(nums[i] == value2)
            freq2 += 1;
        }

        if(freq1 > n/3)
        ans.add(value1);

        if(freq2 > n/3)
        ans.add(value2);

        return ans;
    }
}
// TC : O(2N)
// SC : O(1)
