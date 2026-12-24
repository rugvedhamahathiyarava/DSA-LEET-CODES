class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        
        // Step 1: Mark the presence of numbers by negating values at corresponding indices
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1;
            if (nums[index] > 0) {
                nums[index] = -nums[index];
            }
        }
        
        // Step 2: Any index with a positive value means that index + 1 is missing
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                result.add(i + 1);
            }
        }
        
        return result;
    }
}
