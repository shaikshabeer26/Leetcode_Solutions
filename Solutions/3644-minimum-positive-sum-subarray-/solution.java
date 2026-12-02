class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        // Start recursion from index 0 with initial minSum set to Integer.MAX_VALUE
        int result = sumfunction(nums, 0, l, r, Integer.MAX_VALUE);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    public int sumfunction(List<Integer> nums, int start, int l, int r, int minSum) {
        int size = nums.size();

        // Base case: stop when there aren't enough elements left for a subarray of length l
        if (start + l > size) {
            return minSum;
        }

        // Check all valid subarray lengths (from l to r) starting at 'start'
        int currentSum = 0;
        for (int end = start; end < size && (end - start + 1) <= r; end++) {
            currentSum += nums.get(end);
            int length = end - start + 1;

            if (length >= l && currentSum > 0) {
                minSum = Math.min(minSum, currentSum);
            }
        }

        // Move to the next starting index
        return sumfunction(nums, start + 1, l, r, minSum);
    }
}
