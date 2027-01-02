class Solution {
    private final java.util.Map<String, java.util.List<Integer>> memo = new java.util.HashMap<>();

    public java.util.List<Integer> diffWaysToCompute(String expression) {
        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        java.util.List<Integer> results = new java.util.ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*') {
                java.util.List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                java.util.List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int l : left) {
                    for (int r : right) {
                        if (ch == '+') {
                            results.add(l + r);
                        } else if (ch == '-') {
                            results.add(l - r);
                        } else {
                            results.add(l * r);
                        }
                    }
                }
            }
        }

        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }

        memo.put(expression, results);
        return results;
    }
}
