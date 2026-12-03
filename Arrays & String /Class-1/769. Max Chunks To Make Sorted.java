class Solution {
    public int maxChunksToSorted(int[] arr) {
        int chunksCount = 0;
        int maximumValue = -1;
        for(int i = 0; i < arr.length; i++)
        {
            maximumValue = Math.max(arr[i], maximumValue);
            if(maximumValue == i)
            chunksCount += 1;
        }
        return chunksCount;
    }
}
// TC : O(N)
// SC : O(1)
