class Solution {
    public java.util.List<java.util.List<Integer>> permuteUnique(int[] nums) {
        java.util.Arrays.sort(nums);
        java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new java.util.ArrayList<>(), result);
        return result;
    }

    private void backtrack(
            int[] nums,
            boolean[] used,
            java.util.List<Integer> current,
            java.util.List<java.util.List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new java.util.ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
