class Solution {
    public long countBadPairs(int[] nums) {
        long n = nums.length;
        long totalPairs = n * (n - 1) / 2;
        long goodPairs = 0;
        java.util.Map<Integer, Long> freq = new java.util.HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;
            long count = freq.getOrDefault(key, 0L);
            goodPairs += count;
            freq.put(key, count + 1);
        }

        return totalPairs - goodPairs;
    }
}
