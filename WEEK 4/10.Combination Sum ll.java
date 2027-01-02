class Solution {
    public java.util.List<java.util.List<Integer>> combinationSum2(int[] candidates, int target) {
        java.util.Arrays.sort(candidates);
        java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
        backtrack(0, candidates, target, new java.util.ArrayList<>(), result);
        return result;
    }

    private void backtrack(
            int start,
            int[] candidates,
            int remain,
            java.util.List<Integer> current,
            java.util.List<java.util.List<Integer>> result) {
        if (remain == 0) {
            result.add(new java.util.ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remain) {
                break;
            }
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            current.add(candidates[i]);
            backtrack(i + 1, candidates, remain - candidates[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
