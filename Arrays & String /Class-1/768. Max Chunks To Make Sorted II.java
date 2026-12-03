class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        int[] suffixMinimum = new int[n];
        suffixMinimum[n - 1] = arr[n - 1];
        int chunksCount = 1, prefixMax = -1;;
        // Find suffix-min for every index
        for(int i = n - 2; i >= 0; i--)
        {
            suffixMinimum[i] = Math.min(suffixMinimum[i + 1] , arr[i]);
        }
        // Find allowed splits 
        for(int i = 0; i < n - 1; i++)
        {
            prefixMax = Math.max(prefixMax , arr[i]);
            if(prefixMax <= suffixMinimum[i + 1])
            chunksCount += 1;
        }
        return chunksCount;
    }
}
// TC : N(To find suffix-min) + N (To find chunks count) => O(2N)
// SC : O(N) (To store suffix-min)
