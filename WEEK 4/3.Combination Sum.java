class Solution {
    public java.util.List<java.util.List<Integer>> combinationSum(int[] candidates, int target) {
        java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
        backtrack(0, candidates, target, new java.util.ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int[] candidates, int remain, java.util.List<Integer> current, java.util.List<java.util.List<Integer>> result) {
        if (remain == 0) {
            result.add(new java.util.ArrayList<>(current));
            return;
        }
        if (remain < 0) {
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            current.add(candidates[i]);
            backtrack(i, candidates, remain - candidates[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
