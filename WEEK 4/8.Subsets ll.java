class Solution {
    public java.util.List<java.util.List<Integer>> subsetsWithDup(int[] nums) {
        java.util.Arrays.sort(nums);
        java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
        backtrack(0, nums, new java.util.ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int[] nums, java.util.List<Integer> current, java.util.List<java.util.List<Integer>> result) {
        result.add(new java.util.ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(i + 1, nums, current, result);
            current.remove(current.size() - 1);
        }
    }
}
